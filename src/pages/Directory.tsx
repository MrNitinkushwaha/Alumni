import { useState, useEffect, useCallback, useRef } from 'react'
import { motion, useMotionValue, useSpring, useTransform } from 'framer-motion'
import { Search, Filter, Users, MapPin, GraduationCap } from 'lucide-react'
import { Card, CardContent } from '@/components/ui/card'
import { Input } from '@/components/ui/input'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { Avatar, AvatarFallback, AvatarImage } from '@/components/ui/avatar'
import { useAlumniStore } from '@/store/alumni-store'
import { User } from '@/store/user-store'

const departments = [
  'Computer Science',
  'Electrical Engineering',
  'Mechanical Engineering',
  'Business Administration',
  'Marketing',
  'Finance',
  'Data Science',
]

const industries = [
  'Technology',
  'Finance',
  'Healthcare',
  'Consulting',
  'Automotive',
  'Entertainment',
  'Sports',
]

const graduationYears = Array.from({ length: 20 }, (_, i) => 2026 - i)

// Parallax Card Component with 3D Tilt Effect
function ParallaxCard({ alumni, index }: { alumni: User; index: number }) {
  const ref = useRef<HTMLDivElement>(null)
  const x = useMotionValue(0)
  const y = useMotionValue(0)
  
  const mouseXSpring = useSpring(x)
  const mouseYSpring = useSpring(y)
  
  const rotateX = useTransform(mouseYSpring, [-0.5, 0.5], ["17.5deg", "-17.5deg"])
  const rotateY = useTransform(mouseXSpring, [-0.5, 0.5], ["-17.5deg", "17.5deg"])

  const handleMouseMove = (e: React.MouseEvent<HTMLDivElement>) => {
    if (!ref.current) return
    const rect = ref.current.getBoundingClientRect()
    const width = rect.width
    const height = rect.height
    const mouseX = e.clientX - rect.left
    const mouseY = e.clientY - rect.top
    const xPct = mouseX / width - 0.5
    const yPct = mouseY / height - 0.5
    x.set(xPct)
    y.set(yPct)
  }

  const handleMouseLeave = () => {
    x.set(0)
    y.set(0)
  }

  return (
    <motion.div
      ref={ref}
      onMouseMove={handleMouseMove}
      onMouseLeave={handleMouseLeave}
      style={{
        rotateX,
        rotateY,
        transformStyle: "preserve-3d",
      }}
      initial={{ opacity: 0, y: 50 }}
      animate={{ opacity: 1, y: 0 }}
      transition={{ duration: 0.5, delay: index * 0.1 }}
      className="relative"
    >
      <Card className="hover:shadow-xl transition-shadow duration-300">
        <CardContent className="pt-6">
          <div className="flex items-start gap-4">
            <Avatar className="h-16 w-16">
              <AvatarImage src={alumni.avatar} alt={alumni.name} />
              <AvatarFallback className="text-lg">
                {alumni.name.charAt(0)}
              </AvatarFallback>
            </Avatar>
            <div className="flex-1 min-w-0">
              <div className="flex items-center justify-between mb-1">
                <h3 className="font-semibold text-lg truncate">{alumni.name}</h3>
                {alumni.isAvailableForMentoring && (
                  <Badge variant="secondary" className="text-xs">
                    Mentor
                  </Badge>
                )}
              </div>
              <p className="text-sm text-muted-foreground mb-2">
                {alumni.position} at {alumni.company}
              </p>
              <div className="flex flex-wrap gap-2 mb-3">
                <Badge variant="outline" className="text-xs">
                  <GraduationCap className="h-3 w-3 mr-1" />
                  {alumni.graduationYear}
                </Badge>
                <Badge variant="outline" className="text-xs">
                  {alumni.department}
                </Badge>
                <Badge variant="outline" className="text-xs">
                  {alumni.industry}
                </Badge>
              </div>
              <div className="flex items-center gap-1 text-sm text-muted-foreground mb-3">
                <MapPin className="h-4 w-4" />
                {alumni.location}
              </div>
              <div className="flex flex-wrap gap-1 mb-4">
                {alumni.skills.slice(0, 3).map((skill) => (
                  <span
                    key={skill}
                    className="text-xs px-2 py-1 bg-muted rounded-full"
                  >
                    {skill}
                  </span>
                ))}
                {alumni.skills.length > 3 && (
                  <span className="text-xs px-2 py-1 text-muted-foreground">
                    +{alumni.skills.length - 3} more
                  </span>
                )}
              </div>
              <div className="flex gap-2">
                <Button size="sm" className="flex-1">
                  Connect
                </Button>
                <Button size="sm" variant="outline" className="flex-1">
                  Message
                </Button>
              </div>
            </div>
          </div>
        </CardContent>
      </Card>
    </motion.div>
  )
}

// Reveal on Scroll Component
function RevealOnScroll({ children, index }: { children: React.ReactNode; index: number }) {
  const ref = useRef<HTMLDivElement>(null)
  const [isVisible, setIsVisible] = useState(false)

  useEffect(() => {
    const observer = new IntersectionObserver(
      ([entry]) => {
        if (entry.isIntersecting) {
          setIsVisible(true)
        }
      },
      { threshold: 0.1 }
    )

    if (ref.current) {
      observer.observe(ref.current)
    }

    return () => observer.disconnect()
  }, [])

  return (
    <motion.div
      ref={ref}
      initial={{ opacity: 0, y: 30 }}
      animate={isVisible ? { opacity: 1, y: 0 } : { opacity: 0, y: 30 }}
      transition={{ duration: 0.5, delay: index * 0.05 }}
    >
      {children}
    </motion.div>
  )
}

function AlumniCardSkeleton() {
  return (
    <Card>
      <CardContent className="pt-6">
        <div className="flex items-start gap-4">
          <div className="h-16 w-16 rounded-full skeleton" />
          <div className="flex-1">
            <div className="h-6 w-40 skeleton rounded mb-2" />
            <div className="h-4 w-60 skeleton rounded mb-2" />
            <div className="flex gap-2 mb-3">
              <div className="h-5 w-20 skeleton rounded" />
              <div className="h-5 w-32 skeleton rounded" />
            </div>
            <div className="h-4 w-32 skeleton rounded mb-3" />
            <div className="flex gap-2">
              <div className="h-8 w-20 skeleton rounded" />
              <div className="h-8 w-20 skeleton rounded" />
            </div>
          </div>
        </div>
      </CardContent>
    </Card>
  )
}

export default function Directory() {
  const { alumni, isLoading, hasMore, filters, setFilters, loadMore } = useAlumniStore()
  const [searchInput, setSearchInput] = useState('')
  const [showFilters, setShowFilters] = useState(false)

  // Debounced search
  useEffect(() => {
    const timer = setTimeout(() => {
      setFilters({ ...filters, search: searchInput })
    }, 300)
    return () => clearTimeout(timer)
  }, [searchInput])

  // Load initial data
  useEffect(() => {
    if (alumni.length === 0) {
      loadMore()
    }
  }, [])

  // Infinite scroll
  const handleScroll = useCallback(() => {
    if (
      window.innerHeight + document.documentElement.scrollTop >=
      document.documentElement.offsetHeight - 500 &&
      !isLoading &&
      hasMore
    ) {
      loadMore()
    }
  }, [isLoading, hasMore, loadMore])

  useEffect(() => {
    window.addEventListener('scroll', handleScroll)
    return () => window.removeEventListener('scroll', handleScroll)
  }, [handleScroll])

  return (
    <div className="space-y-6">
      {/* Header */}
      <div className="flex flex-col sm:flex-row sm:items-center sm:justify-between gap-4">
        <div>
          <h1 className="text-3xl font-bold">Alumni Directory</h1>
          <p className="text-muted-foreground">
            Connect with {alumni.length > 0 ? '12,500+' : '...'} alumni worldwide
          </p>
        </div>
      </div>

      {/* Search and Filters */}
      <div className="space-y-4">
        <div className="flex flex-col sm:flex-row gap-4">
          <div className="relative flex-1">
            <Search className="absolute left-3 top-1/2 -translate-y-1/2 h-4 w-4 text-muted-foreground" />
            <Input
              placeholder="Search by name or skills..."
              className="pl-10"
              value={searchInput}
              onChange={(e) => setSearchInput(e.target.value)}
            />
          </div>
          <Button
            variant="outline"
            onClick={() => setShowFilters(!showFilters)}
            className="sm:w-auto"
          >
            <Filter className="h-4 w-4 mr-2" />
            Filters
          </Button>
        </div>

        {/* Filter Panel */}
        {showFilters && (
          <Card>
            <CardContent className="pt-6">
              <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4">
                <div>
                  <label className="text-sm font-medium mb-2 block">
                    Graduation Year
                  </label>
                  <select
                    className="w-full h-10 rounded-md border border-input bg-background px-3 py-2"
                    value={filters.graduationYear || ''}
                    onChange={(e) =>
                      setFilters({
                        ...filters,
                        graduationYear: e.target.value ? Number(e.target.value) : undefined,
                      })
                    }
                  >
                    <option value="">All Years</option>
                    {graduationYears.map((year) => (
                      <option key={year} value={year}>
                        {year}
                      </option>
                    ))}
                  </select>
                </div>
                <div>
                  <label className="text-sm font-medium mb-2 block">
                    Department
                  </label>
                  <select
                    className="w-full h-10 rounded-md border border-input bg-background px-3 py-2"
                    value={filters.department || ''}
                    onChange={(e) =>
                      setFilters({
                        ...filters,
                        department: e.target.value || undefined,
                      })
                    }
                  >
                    <option value="">All Departments</option>
                    {departments.map((dept) => (
                      <option key={dept} value={dept}>
                        {dept}
                      </option>
                    ))}
                  </select>
                </div>
                <div>
                  <label className="text-sm font-medium mb-2 block">Industry</label>
                  <select
                    className="w-full h-10 rounded-md border border-input bg-background px-3 py-2"
                    value={filters.industry || ''}
                    onChange={(e) =>
                      setFilters({
                        ...filters,
                        industry: e.target.value || undefined,
                      })
                    }
                  >
                    <option value="">All Industries</option>
                    {industries.map((ind) => (
                      <option key={ind} value={ind}>
                        {ind}
                      </option>
                    ))}
                  </select>
                </div>
                <div>
                  <label className="text-sm font-medium mb-2 block">
                    Company
                  </label>
                  <Input
                    placeholder="Search company..."
                    value={filters.company || ''}
                    onChange={(e) =>
                      setFilters({ ...filters, company: e.target.value || undefined })
                    }
                  />
                </div>
              </div>
              <div className="mt-4 flex justify-end">
                <Button
                  variant="ghost"
                  onClick={() => {
                    setFilters({})
                    setSearchInput('')
                  }}
                >
                  Clear Filters
                </Button>
              </div>
            </CardContent>
          </Card>
        )}
      </div>

      {/* Alumni Grid with Parallax Cards */}
      <div className="grid grid-cols-1 md:grid-cols-2 xl:grid-cols-3 gap-6">
        {alumni.map((person, index) => (
          <ParallaxCard key={person.id} alumni={person} index={index} />
        ))}
        {isLoading &&
          Array.from({ length: 3 }).map((_, i) => <AlumniCardSkeleton key={i} />)}
      </div>

      {/* Load More */}
      {!isLoading && hasMore && (
        <div className="text-center">
          <Button variant="outline" onClick={loadMore}>
            Load More Alumni
          </Button>
        </div>
      )}

      {/* No Results */}
      {!isLoading && alumni.length === 0 && (
        <div className="text-center py-12">
          <Users className="h-12 w-12 mx-auto text-muted-foreground mb-4" />
          <h3 className="text-lg font-semibold mb-2">No alumni found</h3>
          <p className="text-muted-foreground">
            Try adjusting your filters or search terms
          </p>
        </div>
      )}
    </div>
  )
}
