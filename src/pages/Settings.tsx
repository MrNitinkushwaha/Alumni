import { useState } from 'react'
import { motion } from 'framer-motion'
import { 
  Moon, 
  Sun, 
  Bell, 
  Shield, 
  User, 
  Palette, 
  Mail,
  Smartphone,
  Save,
  LogOut,
  Trash2
} from 'lucide-react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Badge } from '@/components/ui/badge'
import { useThemeStore } from '@/store/theme-store'
import { useUserStore } from '@/store/user-store'
import { toast } from 'sonner'

export default function Settings() {
  const { theme, setTheme } = useThemeStore()
  const { currentUser, logout } = useUserStore()
  
  const [notifications, setNotifications] = useState({
    email: true,
    push: true,
    events: true,
    jobs: true,
    messages: true,
    newsletter: false
  })
  
  const [privacy, setPrivacy] = useState({
    showEmail: false,
    showPhone: false,
    showCompany: true,
    showProfile: true
  })

  const handleNotificationChange = (key: keyof typeof notifications) => {
    setNotifications(prev => ({ ...prev, [key]: !prev[key] }))
    toast.success('Notification settings updated')
  }

  const handlePrivacyChange = (key: keyof typeof privacy) => {
    setPrivacy(prev => ({ ...prev, [key]: !prev[key] }))
    toast.success('Privacy settings updated')
  }

  const handleLogout = () => {
    logout()
    toast.success('Logged out successfully')
  }

  return (
    <motion.div 
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      className="space-y-6 max-w-4xl mx-auto"
    >
      <div>
        <h1 className="text-3xl font-bold">Settings</h1>
        <p className="text-muted-foreground">Manage your account preferences and settings</p>
      </div>

      {/* Appearance */}
      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <Palette className="h-5 w-5" />
            Appearance
          </CardTitle>
          <CardDescription>Customize how the app looks and feels</CardDescription>
        </CardHeader>
        <CardContent className="space-y-4">
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">Theme</p>
              <p className="text-sm text-muted-foreground">Choose your preferred color scheme</p>
            </div>
            <div className="flex gap-2">
              <Button
                variant={theme === 'light' ? 'default' : 'outline'}
                size="sm"
                onClick={() => setTheme('light')}
              >
                <Sun className="h-4 w-4 mr-2" />
                Light
              </Button>
              <Button
                variant={theme === 'dark' ? 'default' : 'outline'}
                size="sm"
                onClick={() => setTheme('dark')}
              >
                <Moon className="h-4 w-4 mr-2" />
                Dark
              </Button>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Notifications */}
      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <Bell className="h-5 w-5" />
            Notifications
          </CardTitle>
          <CardDescription>Control how you receive notifications</CardDescription>
        </CardHeader>
        <CardContent className="space-y-4">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-3">
              <Mail className="h-4 w-4 text-muted-foreground" />
              <div>
                <p className="font-medium">Email Notifications</p>
                <p className="text-sm text-muted-foreground">Receive updates via email</p>
              </div>
            </div>
            <Button
              variant={notifications.email ? 'default' : 'outline'}
              size="sm"
              onClick={() => handleNotificationChange('email')}
            >
              {notifications.email ? 'On' : 'Off'}
            </Button>
          </div>
          
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-3">
              <Smartphone className="h-4 w-4 text-muted-foreground" />
              <div>
                <p className="font-medium">Push Notifications</p>
                <p className="text-sm text-muted-foreground">Receive push notifications on your device</p>
              </div>
            </div>
            <Button
              variant={notifications.push ? 'default' : 'outline'}
              size="sm"
              onClick={() => handleNotificationChange('push')}
            >
              {notifications.push ? 'On' : 'Off'}
            </Button>
          </div>

          <div className="border-t pt-4">
            <p className="font-medium mb-3">Notification Types</p>
            <div className="flex flex-wrap gap-2">
              <Badge 
                variant={notifications.events ? 'default' : 'outline'}
                className="cursor-pointer"
                onClick={() => handleNotificationChange('events')}
              >
                Events {notifications.events ? '✓' : '○'}
              </Badge>
              <Badge 
                variant={notifications.jobs ? 'default' : 'outline'}
                className="cursor-pointer"
                onClick={() => handleNotificationChange('jobs')}
              >
                Jobs {notifications.jobs ? '✓' : '○'}
              </Badge>
              <Badge 
                variant={notifications.messages ? 'default' : 'outline'}
                className="cursor-pointer"
                onClick={() => handleNotificationChange('messages')}
              >
                Messages {notifications.messages ? '✓' : '○'}
              </Badge>
              <Badge 
                variant={notifications.newsletter ? 'default' : 'outline'}
                className="cursor-pointer"
                onClick={() => handleNotificationChange('newsletter')}
              >
                Newsletter {notifications.newsletter ? '✓' : '○'}
              </Badge>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Privacy */}
      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <Shield className="h-5 w-5" />
            Privacy
          </CardTitle>
          <CardDescription>Control who can see your information</CardDescription>
        </CardHeader>
        <CardContent className="space-y-4">
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">Show Email</p>
              <p className="text-sm text-muted-foreground">Allow others to see your email</p>
            </div>
            <Button
              variant={privacy.showEmail ? 'default' : 'outline'}
              size="sm"
              onClick={() => handlePrivacyChange('showEmail')}
            >
              {privacy.showEmail ? 'Public' : 'Private'}
            </Button>
          </div>
          
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">Show Phone</p>
              <p className="text-sm text-muted-foreground">Allow others to see your phone number</p>
            </div>
            <Button
              variant={privacy.showPhone ? 'default' : 'outline'}
              size="sm"
              onClick={() => handlePrivacyChange('showPhone')}
            >
              {privacy.showPhone ? 'Public' : 'Private'}
            </Button>
          </div>
          
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">Show Company</p>
              <p className="text-sm text-muted-foreground">Display your company on your profile</p>
            </div>
            <Button
              variant={privacy.showCompany ? 'default' : 'outline'}
              size="sm"
              onClick={() => handlePrivacyChange('showCompany')}
            >
              {privacy.showCompany ? 'Visible' : 'Hidden'}
            </Button>
          </div>
          
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">Profile Visibility</p>
              <p className="text-sm text-muted-foreground">Allow your profile to appear in search</p>
            </div>
            <Button
              variant={privacy.showProfile ? 'default' : 'outline'}
              size="sm"
              onClick={() => handlePrivacyChange('showProfile')}
            >
              {privacy.showProfile ? 'Visible' : 'Hidden'}
            </Button>
          </div>
        </CardContent>
      </Card>

      {/* Account */}
      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <User className="h-5 w-5" />
            Account
          </CardTitle>
          <CardDescription>Manage your account settings</CardDescription>
        </CardHeader>
        <CardContent className="space-y-4">
          <div>
            <label className="text-sm font-medium mb-2 block">Display Name</label>
            <Input defaultValue={currentUser?.name} />
          </div>
          <div>
            <label className="text-sm font-medium mb-2 block">Email</label>
            <Input defaultValue={currentUser?.email} type="email" />
          </div>
          <Button>
            <Save className="h-4 w-4 mr-2" />
            Save Changes
          </Button>
        </CardContent>
      </Card>

      {/* Danger Zone */}
      <Card className="border-destructive">
        <CardHeader>
          <CardTitle className="flex items-center gap-2 text-destructive">
            <LogOut className="h-5 w-5" />
            Danger Zone
          </CardTitle>
          <CardDescription>Irreversible account actions</CardDescription>
        </CardHeader>
        <CardContent className="space-y-4">
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">Log Out</p>
              <p className="text-sm text-muted-foreground">Sign out of your account on this device</p>
            </div>
            <Button variant="outline" onClick={handleLogout}>
              <LogOut className="h-4 w-4 mr-2" />
              Log Out
            </Button>
          </div>
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">Delete Account</p>
              <p className="text-sm text-muted-foreground">Permanently delete your account and all data</p>
            </div>
            <Button variant="destructive">
              <Trash2 className="h-4 w-4 mr-2" />
              Delete Account
            </Button>
          </div>
        </CardContent>
      </Card>
    </motion.div>
  )
}
