'use client'

import { useState, useEffect } from 'react'
import Lottie from 'lottie-react'

interface SuccessAnimationProps {
  show: boolean
  message?: string
  onComplete?: () => void
}

export default function SuccessAnimation({ 
  show, 
  message = 'Success!',
  onComplete 
}: SuccessAnimationProps) {
  const [animationData, setAnimationData] = useState<any>(null)

  useEffect(() => {
    // Simple checkmark success animation JSON
    const checkmarkAnimation = {
      v: "5.5.7",
      fr: 60,
      ip: 0,
      op: 60,
      w: 200,
      h: 200,
      nm: "Success",
      ddd: 0,
      assets: [],
      layers: [
        {
          ddd: 0,
          ind: 1,
          ty: 4,
          nm: "Check",
          sr: 1,
          ks: {
            o: { a: 0, k: 100 },
            r: { a: 0, k: 0 },
            p: { a: 0, k: [100, 100, 0] },
            a: { a: 0, k: [0, 0, 0] },
            s: { a: 0, k: [100, 100, 100] }
          },
          ao: 0,
          shapes: [
            {
              ty: "gr",
              it: [
                {
                  ind: 0,
                  ty: "sh",
                  ks: {
                    a: 0,
                    k: {
                      i: [[0, 0], [0, 0], [0, 0]],
                      o: [[0, 0], [0, 0], [0, 0]],
                      v: [[-30, 0], [-10, 20], [30, -20]],
                      c: false
                    }
                  }
                },
                {
                  ty: "st",
                  c: { a: 0, k: [0.2, 0.8, 0.4, 1] },
                  o: { a: 0, k: 100 },
                  w: { a: 0, k: 8 },
                  lc: 2,
                  lj: 2
                },
                {
                  ty: "tr",
                  p: { a: 0, k: [0, 0] },
                  a: { a: 0, k: [0, 0] },
                  s: { a: 0, k: [100, 100] },
                  r: { a: 0, k: 0 },
                  o: { a: 0, k: 100 }
                }
              ],
              nm: "Check Mark"
            }
          ],
          ip: 0,
          op: 60,
          st: 0
        },
        {
          ddd: 0,
          ind: 2,
          ty: 4,
          nm: "Circle",
          sr: 1,
          ks: {
            o: { a: 0, k: 100 },
            r: { a: 0, k: 0 },
            p: { a: 0, k: [100, 100, 0] },
            a: { a: 0, k: [0, 0, 0] },
            s: {
              a: 1,
              k: [
                { t: 0, s: [0, 0, 100], i: { x: [0.5], y: [1] }, o: { x: [0.5], y: [0] } },
                { t: 20, s: [110, 110, 100], i: { x: [0.5], y: [1] }, o: { x: [0.5], y: [0] } },
                { t: 30, s: [100, 100, 100] }
              ]
            }
          },
          ao: 0,
          shapes: [
            {
              ty: "gr",
              it: [
                {
                  ty: "el",
                  p: { a: 0, k: [0, 0] },
                  s: { a: 0, k: [120, 120] }
                },
                {
                  ty: "st",
                  c: { a: 0, k: [0.2, 0.8, 0.4, 1] },
                  o: { a: 0, k: 100 },
                  w: { a: 0, k: 4 }
                },
                {
                  ty: "fl",
                  c: { a: 0, k: [0.2, 0.8, 0.4, 0.1] },
                  o: { a: 0, k: 100 }
                },
                {
                  ty: "tr",
                  p: { a: 0, k: [0, 0] },
                  a: { a: 0, k: [0, 0] },
                  s: { a: 0, k: [100, 100] },
                  r: { a: 0, k: 0 },
                  o: { a: 0, k: 100 }
                }
              ],
              nm: "Circle Shape"
            }
          ],
          ip: 0,
          op: 60,
          st: 0
        }
      ]
    }
    setAnimationData(checkmarkAnimation)
  }, [])

  if (!show || !animationData) return null

  return (
    <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50">
      <div className="text-center">
        <Lottie 
          animationData={animationData} 
          loop={false}
          autoplay={true}
          style={{ width: 150, height: 150 }}
          onComplete={onComplete}
        />
        <p className="text-white text-xl font-semibold mt-4">{message}</p>
      </div>
    </div>
  )
}
