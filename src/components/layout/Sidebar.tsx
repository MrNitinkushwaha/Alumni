import { Link, useLocation } from 'react-router-dom'
import { 
  LayoutDashboard, 
  Users, 
  MessageSquare, 
  Briefcase, 
  Calendar, 
  User,
  Settings
} from 'lucide-react'
import { cn } from '@/lib/utils'

const navItems = [
  { path: '/app/dashboard', label: 'Dashboard', icon: LayoutDashboard },
  { path: '/app/directory', label: 'Directory', icon: Users },
  { path: '/app/messages', label: 'Messages', icon: MessageSquare },
  { path: '/app/jobs', label: 'Jobs', icon: Briefcase },
  { path: '/app/events', label: 'Events', icon: Calendar },
  { path: '/app/profile', label: 'Profile', icon: User },
  { path: '/app/settings', label: 'Settings', icon: Settings },
]

export default function Sidebar() {
  const location = useLocation()

  return (
    <aside className="hidden lg:flex flex-col fixed left-0 top-16 h-[calc(100vh-4rem)] w-64 border-r border-border bg-background p-4">
      <nav className="space-y-2">
        {navItems.map((item) => {
          const isActive = location.pathname === item.path
          return (
            <Link
              key={item.path}
              to={item.path}
              className={cn(
                "flex items-center gap-3 px-4 py-3 rounded-lg transition-colors",
                isActive
                  ? "bg-primary text-primary-foreground"
                  : "hover:bg-muted text-muted-foreground"
              )}
            >
              <item.icon className="h-5 w-5" />
              <span className="font-medium">{item.label}</span>
            </Link>
          )
        })}
      </nav>

      {/* Quick Stats Card */}
      <div className="mt-auto p-4 bg-muted rounded-lg">
        <h4 className="font-semibold mb-2">Quick Stats</h4>
        <div className="space-y-1 text-sm text-muted-foreground">
          <p>12,500+ Alumni</p>
          <p>250+ Job Postings</p>
          <p>50+ Upcoming Events</p>
        </div>
      </div>
    </aside>
  )
}
