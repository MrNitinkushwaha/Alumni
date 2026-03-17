import { create } from 'zustand'
import { User } from './user-store'

export interface AlumniFilters {
  graduationYear?: number
  department?: string
  industry?: string
  company?: string
  search?: string
}

interface AlumniStore {
  filters: AlumniFilters
  alumni: User[]
  isLoading: boolean
  page: number
  hasMore: boolean
  setFilters: (filters: AlumniFilters) => void
  setPage: (page: number) => void
  loadMore: () => void
  reset: () => void
}

const mockAlumni: User[] = [
  {
    id: '2',
    name: 'Sarah Johnson',
    email: 'sarah.j@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2019,
    department: 'Computer Science',
    company: 'Google',
    position: 'Product Manager',
    industry: 'Technology',
    bio: 'Building products that matter.',
    skills: ['Product Management', 'Agile', 'Data Analysis'],
    isAvailableForMentoring: true,
    location: 'New York, NY',
  },
  {
    id: '3',
    name: 'Michael Chen',
    email: 'michael.c@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2018,
    department: 'Electrical Engineering',
    company: 'Apple',
    position: 'Hardware Engineer',
    industry: 'Technology',
    bio: 'Passionate about hardware design.',
    skills: ['Circuit Design', 'FPGA', 'Embedded Systems'],
    isAvailableForMentoring: false,
    location: 'Cupertino, CA',
  },
  {
    id: '4',
    name: 'Emily Williams',
    email: 'emily.w@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2021,
    department: 'Business Administration',
    company: 'McKinsey & Company',
    position: 'Consultant',
    industry: 'Consulting',
    bio: 'Helping businesses grow.',
    skills: ['Strategy', 'Financial Analysis', 'Leadership'],
    isAvailableForMentoring: true,
    location: 'Chicago, IL',
  },
  {
    id: '5',
    name: 'David Martinez',
    email: 'david.m@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2017,
    department: 'Mechanical Engineering',
    company: 'Tesla',
    position: 'Senior Engineer',
    industry: 'Automotive',
    bio: 'Driving the future of transportation.',
    skills: ['CAD', 'Thermodynamics', 'Project Management'],
    isAvailableForMentoring: true,
    location: 'Austin, TX',
  },
  {
    id: '6',
    name: 'Jessica Lee',
    email: 'jessica.l@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2022,
    department: 'Data Science',
    company: 'Netflix',
    position: 'Data Scientist',
    industry: 'Entertainment',
    bio: 'Making sense of data.',
    skills: ['Machine Learning', 'Python', 'SQL'],
    isAvailableForMentoring: false,
    location: 'Los Angeles, CA',
  },
  {
    id: '7',
    name: 'Robert Taylor',
    email: 'robert.t@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2016,
    department: 'Finance',
    company: 'Goldman Sachs',
    position: 'Vice President',
    industry: 'Finance',
    bio: 'Expert in investment banking.',
    skills: ['Financial Modeling', 'M&A', 'Risk Management'],
    isAvailableForMentoring: true,
    location: 'New York, NY',
  },
  {
    id: '8',
    name: 'Amanda Brown',
    email: 'amanda.b@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2020,
    department: 'Marketing',
    company: 'Nike',
    position: 'Marketing Manager',
    industry: 'Sports',
    bio: 'Building brands that inspire.',
    skills: ['Digital Marketing', 'Brand Strategy', 'Social Media'],
    isAvailableForMentoring: true,
    location: 'Portland, OR',
  },
  {
    id: '9',
    name: 'Christopher Wilson',
    email: 'chris.w@alumni.edu',
    avatar: 'https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?w=150&h=150&fit=crop&crop=face',
    graduationYear: 2015,
    department: 'Computer Science',
    company: 'Microsoft',
    position: 'Principal Engineer',
    industry: 'Technology',
    bio: 'Building the cloud of tomorrow.',
    skills: ['Cloud Architecture', 'Azure', 'Distributed Systems'],
    isAvailableForMentoring: false,
    location: 'Seattle, WA',
  },
]

export const useAlumniStore = create<AlumniStore>((set, get) => ({
  filters: {},
  alumni: [],
  isLoading: false,
  page: 1,
  hasMore: true,
  setFilters: (filters) => set({ filters, page: 1, alumni: [] }),
  setPage: (page) => set({ page }),
  loadMore: async () => {
    const { page, filters, alumni } = get()
    set({ isLoading: true })
    
    // Simulate API call
    await new Promise((resolve) => setTimeout(resolve, 1000))
    
    let filtered = [...mockAlumni]
    
    if (filters.graduationYear) {
      filtered = filtered.filter((a) => a.graduationYear === filters.graduationYear)
    }
    if (filters.department) {
      filtered = filtered.filter((a) => a.department === filters.department)
    }
    if (filters.industry) {
      filtered = filtered.filter((a) => a.industry === filters.industry)
    }
    if (filters.company) {
      filtered = filtered.filter((a) => a.company.toLowerCase().includes(filters.company!.toLowerCase()))
    }
    if (filters.search) {
      const search = filters.search.toLowerCase()
      filtered = filtered.filter(
        (a) =>
          a.name.toLowerCase().includes(search) ||
          a.skills.some((s) => s.toLowerCase().includes(search))
      )
    }
    
    const pageSize = 4
    const start = (page - 1) * pageSize
    const end = start + pageSize
    const newAlumni = filtered.slice(start, end)
    
    set({
      alumni: [...alumni, ...newAlumni],
      page: page + 1,
      hasMore: end < filtered.length,
      isLoading: false,
    })
  },
  reset: () => set({ filters: {}, alumni: [], page: 1, hasMore: true }),
}))
