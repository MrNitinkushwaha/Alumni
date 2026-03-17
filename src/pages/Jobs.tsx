import { useState } from 'react'
import { Briefcase, MapPin, Clock, DollarSign, Building, Users, Search, Filter, ExternalLink } from 'lucide-react'
import { Card, CardContent } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { Input } from '@/components/ui/input'
import { Avatar, AvatarFallback, AvatarImage } from '@/components/ui/avatar'

interface Job {
  id: string
  title: string
  company: string
  companyLogo: string
  location: string
  type: string
  salary: string
  postedBy: string
  postedByAvatar: string
  postedDate: string
  description: string
  requirements: string[]
  isAlumniReferral: boolean
  easyApply: boolean
}

const jobs: Job[] = [
  {
    id: '1',
    title: 'Senior Software Engineer',
    company: 'Google',
    companyLogo: 'https://images.unsplash.com/photo-2023488838815-55cdd3edd2ca?w=100&h=100&fit=crop',
    location: 'Mountain View, CA',
    type: 'Full-time',
    salary: '$150k - $200k',
    postedBy: 'Sarah Johnson',
    postedByAvatar: 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=150&h=150&fit=crop&crop=face',
    postedDate: '2 days ago',
    description: 'We are looking for a Senior Software Engineer to join our team and work on cutting-edge technologies.',
    requirements: ['5+ years experience', 'React', 'TypeScript', 'Cloud services'],
    isAlumniReferral: true,
    easyApply: true,
  },
  {
    id: '2',
    title: 'Product Manager',
    company: 'Apple',
    companyLogo: 'https://images.unsplash.com/photo-1611532736597-de2d4265fba3?w=100&h=100&fit=crop',
    location: 'Cupertino, CA',
    type: 'Full-time',
    salary: '$130k - $180k',
    postedBy: 'Michael Chen',
    postedByAvatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150&h=150&fit=crop&crop=face',
    postedDate: '3 days ago',
    description: 'Join our product team to build amazing experiences for millions of users.',
    requirements: ['3+ years experience', 'Product Strategy', 'Data Analysis'],
    isAlumniReferral: true,
    easyApply: true,
  },
  {
    id: '3',
    title: 'Data Scientist',
    company: 'Netflix',
    companyLogo: 'https://images.unsplash.com/photo-1574375927938-d5a98e8efe85?w=100&h=100&fit=crop',
    location: 'Los Angeles, CA',
    type: 'Full-time',
    salary: '$140k - $190k',
    postedBy: 'Jessica Lee',
    postedByAvatar: 'https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150&h=150&fit=crop&crop=face',
    postedDate: '5 days ago',
    description: 'Use data to drive product decisions and personalization algorithms.',
    requirements: ['Python', 'Machine Learning', 'SQL', 'Statistics'],
    isAlumniReferral: false,
    easyApply: true,
  },
  {
    id: '4',
    title: 'UX Designer',
    company: 'Airbnb',
    companyLogo: 'https://images.unsplash.com/photo-1560179707-f14e90ef3623?w=100&h=100&fit=crop',
    location: 'San Francisco, CA',
    type: 'Full-time',
    salary: '$100k - $140k',
    postedBy: 'Emily Williams',
    postedByAvatar: 'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=150&h=150&fit=crop&crop=face',
    postedDate: '1 week ago',
    description: 'Design beautiful experiences for travelers around the world.',
    requirements: ['Figma', 'User Research', 'Prototyping'],
    isAlumniReferral: true,
    easyApply: false,
  },
  {
    id: '5',
    title: 'Marketing Manager',
    company: 'Nike',
    companyLogo: 'https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=100&h=100&fit=crop',
    location: 'Portland, OR',
    type: 'Full-time',
    salary: '$90k - $120k',
    postedBy: 'Amanda Brown',
    postedByAvatar: 'https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=150&h=150&fit=crop&crop=face',
    postedDate: '1 week ago',
    description: 'Lead marketing campaigns for the world\'s leading sports brand.',
    requirements: ['Digital Marketing', 'Brand Strategy', 'Analytics'],
    isAlumniReferral: true,
    easyApply: true,
  },
]

export default function Jobs() {
  const [searchTerm, setSearchTerm] = useState('')
  const [showFilters, setShowFilters] = useState(false)

  const filteredJobs = jobs.filter((job) =>
    job.title.toLowerCase().includes(searchTerm.toLowerCase()) ||
    job.company.toLowerCase().includes(searchTerm.toLowerCase()) ||
    job.description.toLowerCase().includes(searchTerm.toLowerCase())
  )

  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-3xl font-bold">Job Board</h1>
          <p className="text-muted-foreground">
            Find your next opportunity with alumni referrals
          </p>
        </div>
        <Button>
          <Briefcase className="h-4 w-4 mr-2" />
          Post a Job
        </Button>
      </div>

      {/* Search and Filters */}
      <div className="flex flex-col sm:flex-row gap-4">
        <div className="relative flex-1">
          <Search className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
          <Input
            placeholder="Search jobs..."
            className="pl-10"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>
        <Button variant="outline" onClick={() => setShowFilters(!showFilters)}>
          <Filter className="h-4 w-4 mr-2" />
          Filters
        </Button>
      </div>

      {/* Alumni Referral Banner */}
      <Card className="bg-primary/5 border-primary/20">
        <CardContent className="pt-6">
          <div className="flex items-center gap-4">
            <div className="h-12 w-12 bg-primary/10 rounded-full flex items-center justify-center">
              <Users className="h-6 w-6 text-primary" />
            </div>
            <div className="flex-1">
              <h3 className="font-semibold">Alumni Referral Program</h3>
              <p className="text-sm text-muted-foreground">
                Jobs posted by fellow alumni have higher response rates!
              </p>
            </div>
            <Badge variant="default">{jobs.filter(j => j.isAlumniReferral).length} Active</Badge>
          </div>
        </CardContent>
      </Card>

      {/* Job Listings */}
      <div className="space-y-4">
        {filteredJobs.map((job) => (
          <Card key={job.id} className="hover:shadow-lg transition-shadow">
            <CardContent className="pt-6">
              <div className="flex items-start gap-4">
                <img
                  src={job.companyLogo}
                  alt={job.company}
                  className="h-14 w-14 rounded-lg object-cover"
                />
                <div className="flex-1">
                  <div className="flex items-start justify-between">
                    <div>
                      <h3 className="font-semibold text-lg">{job.title}</h3>
                      <div className="flex items-center gap-2 text-sm text-muted-foreground mb-2">
                        <Building className="h-4 w-4" />
                        {job.company}
                        {job.isAlumniReferral && (
                          <Badge variant="secondary" className="ml-2">
                            Alumni Referral
                          </Badge>
                        )}
                      </div>
                    </div>
                    {job.easyApply && (
                      <Badge variant="outline" className="text-green-500 border-green-500">
                        Easy Apply
                      </Badge>
                    )}
                  </div>
                  
                  <div className="flex flex-wrap gap-4 text-sm text-muted-foreground mb-4">
                    <div className="flex items-center gap-1">
                      <MapPin className="h-4 w-4" />
                      {job.location}
                    </div>
                    <div className="flex items-center gap-1">
                      <Briefcase className="h-4 w-4" />
                      {job.type}
                    </div>
                    <div className="flex items-center gap-1">
                      <DollarSign className="h-4 w-4" />
                      {job.salary}
                    </div>
                    <div className="flex items-center gap-1">
                      <Clock className="h-4 w-4" />
                      {job.postedDate}
                    </div>
                  </div>

                  <p className="text-sm text-muted-foreground mb-4">{job.description}</p>

                  <div className="flex flex-wrap gap-2 mb-4">
                    {job.requirements.map((req) => (
                      <Badge key={req} variant="outline">
                        {req}
                      </Badge>
                    ))}
                  </div>

                  <div className="flex items-center justify-between">
                    <div className="flex items-center gap-2">
                      <Avatar className="h-6 w-6">
                        <AvatarImage src={job.postedByAvatar} alt={job.postedBy} />
                        <AvatarFallback className="text-xs">
                          {job.postedBy.charAt(0)}
                        </AvatarFallback>
                      </Avatar>
                      <span className="text-sm text-muted-foreground">
                        Posted by {job.postedBy}
                      </span>
                    </div>
                    <div className="flex gap-2">
                      <Button variant="outline" size="sm">
                        <ExternalLink className="h-4 w-4 mr-2" />
                        View
                      </Button>
                      {job.easyApply ? (
                        <Button size="sm">Easy Apply</Button>
                      ) : (
                        <Button size="sm" variant="outline">Apply</Button>
                      )}
                    </div>
                  </div>
                </div>
              </div>
            </CardContent>
          </Card>
        ))}
      </div>

      {filteredJobs.length === 0 && (
        <div className="text-center py-12">
          <Briefcase className="h-12 w-12 mx-auto text-muted-foreground mb-4" />
          <h3 className="text-lg font-semibold mb-2">No jobs found</h3>
          <p className="text-muted-foreground">
            Try adjusting your search terms
          </p>
        </div>
      )}
    </div>
  )
}
