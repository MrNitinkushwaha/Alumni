import { useState } from 'react'
import { Calendar, MapPin, Users, Clock, Image, Search } from 'lucide-react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { Input } from '@/components/ui/input'

interface Event {
  id: string
  title: string
  description: string
  date: string
  time: string
  location: string
  isVirtual: boolean
  image: string
  attendees: number
  maxAttendees: number
  organizer: string
  category: string
}

const events: Event[] = [
  {
    id: '1',
    title: 'Annual Alumni Reunion 2026',
    description: 'Join us for our biggest event of the year! Connect with old friends, make new connections, and celebrate our shared history.',
    date: 'March 15, 2026',
    time: '6:00 PM',
    location: 'Grand Ballroom, College Campus',
    isVirtual: false,
    image: 'https://images.unsplash.com/photo-1540575467063-178a50c2df87?w=500&h=300&fit=crop',
    attendees: 150,
    maxAttendees: 300,
    organizer: 'Alumni Association',
    category: 'Reunion',
  },
  {
    id: '2',
    title: 'Tech Industry Networking Night',
    description: 'Meet fellow alumni working in technology. Share experiences, learn about job opportunities, and build your professional network.',
    date: 'March 20, 2026',
    time: '7:00 PM',
    location: 'Virtual Event',
    isVirtual: true,
    image: 'https://images.unsplash.com/photo-1515187029135-18ee286d815b?w=500&h=300&fit=crop',
    attendees: 75,
    maxAttendees: 100,
    organizer: 'Tech Chapter',
    category: 'Networking',
  },
  {
    id: '3',
    title: 'Career Workshop: Interview Skills',
    description: 'Learn effective interview techniques from alumni who have successfully navigated the job market.',
    date: 'March 25, 2026',
    time: '2:00 PM',
    location: 'Virtual Event',
    isVirtual: true,
    image: 'https://images.unsplash.com/photo-1552664730-d307ca884978?w=500&h=300&fit=crop',
    attendees: 45,
    maxAttendees: 50,
    organizer: 'Career Services',
    category: 'Workshop',
  },
  {
    id: '4',
    title: 'Homecoming Game Tailgate',
    description: 'Cheer on our team at the homecoming game! Food, drinks, and great company await.',
    date: 'April 10, 2026',
    time: '4:00 PM',
    location: 'Stadium Parking Lot',
    isVirtual: false,
    image: 'https://images.unsplash.com/photo-1461896836934- voices-1be7c87bcd2?w=500&h=300&fit=crop',
    attendees: 200,
    maxAttendees: 500,
    organizer: 'Sports Committee',
    category: 'Sports',
  },
  {
    id: '5',
    title: 'Mentorship Program Kickoff',
    description: 'Launch of our new mentorship program. Meet potential mentors and mentees and find your perfect match.',
    date: 'April 5, 2026',
    time: '5:30 PM',
    location: 'Alumni House',
    isVirtual: false,
    image: 'https://images.unsplash.com/photo-1523580494863-6f3031224c94?w=500&h=300&fit=crop',
    attendees: 60,
    maxAttendees: 80,
    organizer: 'Mentorship Committee',
    category: 'Mentorship',
  },
]

const categories = ['All', 'Reunion', 'Networking', 'Workshop', 'Sports', 'Mentorship']

export default function Events() {
  const [searchTerm, setSearchTerm] = useState('')
  const [selectedCategory, setSelectedCategory] = useState('All')

  const filteredEvents = events.filter((event) => {
    const matchesSearch = event.title.toLowerCase().includes(searchTerm.toLowerCase()) ||
      event.description.toLowerCase().includes(searchTerm.toLowerCase())
    const matchesCategory = selectedCategory === 'All' || event.category === selectedCategory
    return matchesSearch && matchesCategory
  })

  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-3xl font-bold">Events</h1>
          <p className="text-muted-foreground">
            Discover upcoming reunions, networking events, and more
          </p>
        </div>
        <Button>
          <Calendar className="h-4 w-4 mr-2" />
          Create Event
        </Button>
      </div>

      {/* Search and Filters */}
      <div className="flex flex-col sm:flex-row gap-4">
        <div className="relative flex-1">
          <Search className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
          <Input
            placeholder="Search events..."
            className="pl-10"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
        <div className="flex gap-2 flex-wrap">
          {categories.map((category) => (
            <Button
              key={category}
              variant={selectedCategory === category ? 'default' : 'outline'}
              size="sm"
              onClick={() => setSelectedCategory(category)}
            >
              {category}
            </Button>
          ))}
        </div>
      </div>

      {/* Featured Event */}
      <Card className="overflow-hidden">
        <div className="relative h-64 md:h-80">
          <img
            src={events[0].image}
            alt={events[0].title}
            className="w-full h-full object-cover"
          />
          <div className="absolute inset-0 bg-gradient-to-t from-black/80 to-transparent" />
          <div className="absolute bottom-0 left-0 right-0 p-6 text-white">
            <Badge className="mb-2">{events[0].category}</Badge>
            <h2 className="text-2xl md:text-3xl font-bold mb-2">{events[0].title}</h2>
            <p className="text-sm md:text-base opacity-90 mb-4 line-clamp-2">{events[0].description}</p>
            <div className="flex flex-wrap gap-4 text-sm">
              <div className="flex items-center gap-1">
                <Calendar className="h-4 w-4" />
                {events[0].date}
              </div>
              <div className="flex items-center gap-1">
                <Clock className="h-4 w-4" />
                {events[0].time}
              </div>
              <div className="flex items-center gap-1">
                <MapPin className="h-4 w-4" />
                {events[0].location}
              </div>
            </div>
          </div>
        </div>
        <CardContent className="pt-4">
          <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
            <div className="flex items-center gap-4">
              <div className="flex items-center gap-1 text-sm text-muted-foreground">
                <Users className="h-4 w-4" />
                {events[0].attendees} / {events[0].maxAttendees} attending
              </div>
              <div className="h-2 w-32 bg-muted rounded-full overflow-hidden">
                <div
                  className="h-full bg-primary rounded-full"
                  style={{ width: `${(events[0].attendees / events[0].maxAttendees) * 100}%` }}
                />
              </div>
            </div>
            <div className="flex gap-2">
              <Button variant="outline">
                <Image className="h-4 w-4 mr-2" />
                Gallery
              </Button>
              <Button>RSVP Now</Button>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Upcoming Events Grid */}
      <div>
        <h2 className="text-xl font-semibold mb-4">Upcoming Events</h2>
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
          {filteredEvents.slice(1).map((event) => (
            <Card key={event.id} className="overflow-hidden hover:shadow-lg transition-shadow">
              <div className="relative h-48">
                <img
                  src={event.image}
                  alt={event.title}
                  className="w-full h-full object-cover"
                />
                {event.isVirtual && (
                  <Badge className="absolute top-3 right-3">Virtual</Badge>
                )}
              </div>
              <CardHeader className="pb-2">
                <div className="flex items-start justify-between">
                  <Badge variant="outline" className="mb-2">{event.category}</Badge>
                </div>
                <CardTitle className="text-lg">{event.title}</CardTitle>
                <CardDescription className="line-clamp-2">{event.description}</CardDescription>
              </CardHeader>
              <CardContent>
                <div className="space-y-2 text-sm text-muted-foreground mb-4">
                  <div className="flex items-center gap-2">
                    <Calendar className="h-4 w-4" />
                    {event.date}
                  </div>
                  <div className="flex items-center gap-2">
                    <Clock className="h-4 w-4" />
                    {event.time}
                  </div>
                  <div className="flex items-center gap-2">
                    <MapPin className="h-4 w-4" />
                    {event.location}
                  </div>
                </div>
                <div className="flex items-center justify-between">
                  <div className="flex items-center gap-1 text-sm text-muted-foreground">
                    <Users className="h-4 w-4" />
                    {event.attendees}/{event.maxAttendees}
                  </div>
                  <Button size="sm" variant="outline">
                    Details
                  </Button>
                </div>
              </CardContent>
            </Card>
          ))}
        </div>
      </div>

      {filteredEvents.length === 0 && (
        <div className="text-center py-12">
          <Calendar className="h-12 w-12 mx-auto text-muted-foreground mb-4" />
          <h3 className="text-lg font-semibold mb-2">No events found</h3>
          <p className="text-muted-foreground">
            Try adjusting your search or filters
          </p>
        </div>
      )}
    </div>
  )
}
