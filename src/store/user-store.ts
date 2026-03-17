import { create } from 'zustand'

export interface User {
  id: string
  name: string
  email: string
  avatar: string
  graduationYear: number
  department: string
  company: string
  position: string
  industry: string
  bio: string
  skills: string[]
  isAvailableForMentoring: boolean
  location: string
  linkedIn?: string
  phone?: string
}

interface UserStore {
  currentUser: User | null
  isAuthenticated: boolean
  setCurrentUser: (user: User | null) => void
  updateUser: (updates: Partial<User>) => void
  logout: () => void
}

const mockUser: User = {
  id: '1',
  name: 'John Doe',
  email: 'john.doe@alumni.edu',
  avatar: 'https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=150&h=150&fit=crop&crop=face',
  graduationYear: 2020,
  department: 'Computer Science',
  company: 'Tech Corp',
  position: 'Senior Software Engineer',
  industry: 'Technology',
  bio: 'Passionate about building great products and helping fellow alumni.',
  skills: ['React', 'TypeScript', 'Node.js', 'Python', 'AWS'],
  isAvailableForMentoring: true,
  location: 'San Francisco, CA',
  linkedIn: 'linkedin.com/in/johndoe',
  phone: '+1 (555) 123-4567',
}

export const useUserStore = create<UserStore>((set) => ({
  currentUser: mockUser,
  isAuthenticated: true,
  setCurrentUser: (user) => set({ currentUser: user, isAuthenticated: !!user }),
  updateUser: (updates) =>
    set((state) => ({
      currentUser: state.currentUser ? { ...state.currentUser, ...updates } : null,
    })),
  logout: () => set({ currentUser: null, isAuthenticated: false }),
}))
