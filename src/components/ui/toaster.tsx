import { Toaster as Sonner } from "@/components/ui/sonner"

type ToasterProps = React.ComponentProps<typeof Sonner>

const Toaster = ({ ...props }: ToasterProps) => {
  return (
    <Sonner
      className="toaster group pointer-events-auto fixed bottom-4 right-4 z-[9999] flex flex-col gap-2 w-[390px] max-w-[100vw] p-4"
      theme="light"
      {...props}
    />
  )
}

export { Toaster }
