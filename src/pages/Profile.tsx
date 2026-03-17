import { useState } from 'react'
import { MapPin, Mail, Phone, Linkedin, GraduationCap, Building, Briefcase, Edit2, Save, X } from 'lucide-react'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { Avatar, AvatarFallback, AvatarImage } from '@/components/ui/avatar'
import { Input } from '@/components/ui/input'
import { useUserStore } from '@/store/user-store'

export default function Profile() {
  const { currentUser, updateUser } = useUserStore()
  const [isEditing, setIsEditing] = useState(false)
  const [editedUser, setEditedUser] = useState(currentUser)

  const handleSave = () => {
    if (editedUser) {
      updateUser(editedUser)
    }
    setIsEditing(false)
  }

  const handleCancel = () => {
    setEditedUser(currentUser)
    setIsEditing(false)
  }

  if (!currentUser) {
    return <div>Please log in to view your profile.</div>
  }

  return (
    <div className="space-y-6">
      {/* Profile Header */}
      <Card>
        <CardContent className="pt-6">
          <div className="flex flex-col md:flex-row gap-6">
            {/* Avatar Section */}
            <div className="flex flex-col items-center">
              <Avatar className="h-32 w-32">
                <AvatarImage src={currentUser.avatar} alt={currentUser.name} />
                <AvatarFallback className="text-2xl">
                  {currentUser.name.charAt(0)}
                </AvatarFallback>
              </Avatar>
              {isEditing && (
                <Button variant="outline" size="sm" className="mt-4">
                  Change Photo
                </Button>
              )}
            </div>

            {/* Info Section */}
            <div className="flex-1">
              <div className="flex items-start justify-between mb-4">
                <div>
                  {isEditing ? (
                    <Input
                      value={editedUser?.name}
                      onChange={(e) => setEditedUser({ ...editedUser!, name: e.target.value })}
                      className="text-2xl font-bold mb-2"
                    />
                  ) : (
                    <h1 className="text-3xl font-bold">{currentUser.name}</h1>
                  )}
                  {isEditing ? (
                    <Input
                      value={editedUser?.position}
                      onChange={(e) => setEditedUser({ ...editedUser!, position: e.target.value })}
                      className="text-lg text-muted-foreground"
                    />
                  ) : (
                    <p className="text-lg text-muted-foreground">
                      {currentUser.position} at {currentUser.company}
                    </p>
                  )}
                </div>
                {!isEditing ? (
                  <Button variant="outline" onClick={() => setIsEditing(true)}>
                    <Edit2 className="h-4 w-4 mr-2" />
                    Edit Profile
                  </Button>
                ) : (
                  <div className="flex gap-2">
                    <Button variant="outline" onClick={handleCancel}>
                      <X className="h-4 w-4 mr-2" />
                      Cancel
                    </Button>
                    <Button onClick={handleSave}>
                      <Save className="h-4 w-4 mr-2" />
                      Save
                    </Button>
                  </div>
                )}
              </div>

              <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
                <div className="flex items-center gap-2 text-sm">
                  <GraduationCap className="h-4 w-4 text-muted-foreground" />
                  {isEditing ? (
                    <Input
                      value={editedUser?.department}
                      onChange={(e) => setEditedUser({ ...editedUser!, department: e.target.value })}
                    />
                  ) : (
                    <span>{currentUser.department}, Class of {currentUser.graduationYear}</span>
                  )}
                </div>
                <div className="flex items-center gap-2 text-sm">
                  <Building className="h-4 w-4 text-muted-foreground" />
                  {isEditing ? (
                    <Input
                      value={editedUser?.company}
                      onChange={(e) => setEditedUser({ ...editedUser!, company: e.target.value })}
                    />
                  ) : (
                    <span>{currentUser.company}</span>
                  )}
                </div>
                <div className="flex items-center gap-2 text-sm">
                  <MapPin className="h-4 w-4 text-muted-foreground" />
                  {isEditing ? (
                    <Input
                      value={editedUser?.location}
                      onChange={(e) => setEditedUser({ ...editedUser!, location: e.target.value })}
                    />
                  ) : (
                    <span>{currentUser.location}</span>
                  )}
                </div>
                <div className="flex items-center gap-2 text-sm">
                  <Briefcase className="h-4 w-4 text-muted-foreground" />
                  <span>{currentUser.industry}</span>
                </div>
              </div>
            </div>
          </div>
        </CardContent>
      </Card>

      {/* Contact Info */}
      <Card>
        <CardHeader>
          <CardTitle>Contact Information</CardTitle>
        </CardHeader>
        <CardContent className="space-y-4">
          <div className="flex items-center gap-3">
            <Mail className="h-5 w-5 text-muted-foreground" />
            {isEditing ? (
              <Input
                value={editedUser?.email}
                onChange={(e) => setEditedUser({ ...editedUser!, email: e.target.value })}
                className="max-w-md"
              />
            ) : (
              <span>{currentUser.email}</span>
            )}
          </div>
          <div className="flex items-center gap-3">
            <Phone className="h-5 w-5 text-muted-foreground" />
            {isEditing ? (
              <Input
                value={editedUser?.phone}
                onChange={(e) => setEditedUser({ ...editedUser!, phone: e.target.value })}
                className="max-w-md"
              />
            ) : (
              <span>{currentUser.phone || 'Not provided'}</span>
            )}
          </div>
          <div className="flex items-center gap-3">
            <Linkedin className="h-5 w-5 text-muted-foreground" />
            {isEditing ? (
              <Input
                value={editedUser?.linkedIn}
                onChange={(e) => setEditedUser({ ...editedUser!, linkedIn: e.target.value })}
                className="max-w-md"
              />
            ) : (
              <span>{currentUser.linkedIn || 'Not provided'}</span>
            )}
          </div>
        </CardContent>
      </Card>

      {/* Bio */}
      <Card>
        <CardHeader>
          <CardTitle>About</CardTitle>
        </CardHeader>
        <CardContent>
          {isEditing ? (
            <textarea
              value={editedUser?.bio}
              onChange={(e) => setEditedUser({ ...editedUser!, bio: e.target.value })}
              className="w-full h-32 p-3 rounded-md border border-input bg-background"
            />
          ) : (
            <p className="text-muted-foreground">{currentUser.bio}</p>
          )}
        </CardContent>
      </Card>

      {/* Skills */}
      <Card>
        <CardHeader>
          <CardTitle>Skills</CardTitle>
        </CardHeader>
        <CardContent>
          <div className="flex flex-wrap gap-2">
            {currentUser.skills.map((skill) => (
              <Badge key={skill} variant="outline">
                {skill}
              </Badge>
            ))}
            {isEditing && (
              <Button variant="outline" size="sm">
                + Add Skill
              </Button>
            )}
          </div>
        </CardContent>
      </Card>

      {/* Mentorship */}
      <Card>
        <CardHeader>
          <CardTitle>Mentorship</CardTitle>
          <CardDescription>Help fellow alumni by sharing your expertise</CardDescription>
        </CardHeader>
        <CardContent>
          <div className="flex items-center justify-between">
            <div>
              <p className="font-medium">
                {currentUser.isAvailableForMentoring ? 'Available for Mentoring' : 'Not Available for Mentoring'}
              </p>
              <p className="text-sm text-muted-foreground">
                {currentUser.isAvailableForMentoring
                  ? 'You are open to helping junior alumni with career guidance'
                  : 'Toggle to let other alumni know you are open to mentoring'}
              </p>
            </div>
            <Button
              variant={currentUser.isAvailableForMentoring ? 'default' : 'outline'}
              onClick={() => updateUser({ isAvailableForMentoring: !currentUser.isAvailableForMentoring })}
            >
              {currentUser.isAvailableForMentoring ? 'Active' : 'Enable'}
            </Button>
          </div>
        </CardContent>
      </Card>
    </div>
  )
}
