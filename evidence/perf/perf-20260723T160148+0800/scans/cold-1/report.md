# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T160148+0800`
- APK SHA-256：`8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=0，needs_review=0，suppressed=0，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

本场景未产生候选或路径。请结合 coverage 判断；这不是全量安全结论。

## Coverage

```json
{
  "gaps": [
    {
      "errors": [
        "ress: 9977 of 17355 (57%)\nINFO  - progress: 10198 of 17355 (58%)\nINFO  - progress: 10242 of 17355 (59%)\nINFO  - progress: 10326 of 17355 (59%)\nINFO  - progress: 10459 of 17355 (60%)\nINFO  - progress: 10642 of 17355 (61%)\nINFO  - progress: 10775 of 17355 (62%)\nINFO  - progress: 10895 of 17355 (62%)\nINFO  - progress: 11025 of 17355 (63%)\nINFO  - progress: 11248 of 17355 (64%)\nINFO  - progress: 11305 of 17355 (65%)\nINFO  - progress: 11480 of 17355 (66%)\nINFO  - progress: 11808 of 17355 (68%)\nINFO  - progress: 12019 of 17355 (69%)\nINFO  - progress: 12230 of 17355 (70%)\nINFO  - progress: 12343 of 17355 (71%)\nINFO  - progress: 12409 of 17355 (71%)\nINFO  - progress: 12544 of 17355 (72%)\nINFO  - progress: 12776 of 17355 (73%)\nINFO  - progress: 13088 of 17355 (75%)\nINFO  - progress: 13254 of 17355 (76%)\nINFO  - progress: 13556 of 17355 (78%)\nINFO  - progress: 13680 of 17355 (78%)\nINFO  - progress: 13821 of 17355 (79%)\nINFO  - progress: 13938 of 17355 (80%)\nINFO  - progress: 14089 of 17355 (81%)\nINFO  - progress: 14178 of 17355 (81%)\nINFO  - progress: 14290 of 17355 (82%)\nINFO  - progress: 14486 of 17355 (83%)\nINFO  - progress: 14627 of 17355 (84%)\nINFO  - progress: 14837 of 17355 (85%)\nINFO  - progress: 15049 of 17355 (86%)\nINFO  - progress: 15162 of 17355 (87%)\nINFO  - progress: 15317 of 17355 (88%)\nINFO  - progress: 15441 of 17355 (88%)\nINFO  - progress: 15610 of 17355 (89%)\nINFO  - progress: 15725 of 17355 (90%)\nINFO  - progress: 15885 of 17355 (91%)\nINFO  - progress: 16024 of 17355 (92%)\nINFO  - progress: 16206 of 17355 (93%)\nINFO  - progress: 16287 of 17355 (93%)\nINFO  - progress: 16423 of 17355 (94%)\nINFO  - progress: 16548 of 17355 (95%)\nINFO  - progress: 16620 of 17355 (95%)\nINFO  - progress: 16778 of 17355 (96%)\nINFO  - progress: 16859 of 17355 (97%)\nINFO  - progress: 16985 of 17355 (97%)\nINFO  - progress: 17233 of 17355 (99%)\nINFO  - progress: 17329 of 17355 (99%)\n                                                             \nERROR - finished with errors, count: 85\n"
      ],
      "stage": "jadx"
    },
    {
      "errors": [
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java:267:\n `super()` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
          "spans": [
            {
              "end": {
                "col": 28,
                "line": 267,
                "offset": 7
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
              "start": {
                "col": 21,
                "line": 267,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 28,
                  "line": 267,
                  "offset": 7
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
                "start": {
                  "col": 21,
                  "line": 267,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java:585:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 585,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
              "start": {
                "col": 9,
                "line": 585,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 11,
                  "line": 585,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
                "start": {
                  "col": 9,
                  "line": 585,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java:124:\n `super` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
          "spans": [
            {
              "end": {
                "col": 38,
                "line": 124,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
              "start": {
                "col": 33,
                "line": 124,
                "offset": 0
              }
            },
            {
              "end": {
                "col": 38,
                "line": 141,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
              "start": {
                "col": 33,
                "line": 141,
                "offset": 0
              }
            },
            {
              "end": {
                "col": 38,
                "line": 158,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
              "start": {
                "col": 33,
                "line": 158,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 38,
                  "line": 124,
                  "offset": 5
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
                "start": {
                  "col": 33,
                  "line": 124,
                  "offset": 0
                }
              },
              {
                "end": {
                  "col": 38,
                  "line": 141,
                  "offset": 5
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
                "start": {
                  "col": 33,
                  "line": 141,
                  "offset": 0
                }
              },
              {
                "end": {
                  "col": 38,
                  "line": 158,
                  "offset": 5
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
                "start": {
                  "col": 33,
                  "line": 158,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:436:\n `super` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
          "spans": [
            {
              "end": {
                "col": 22,
                "line": 436,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
              "start": {
                "col": 17,
                "line": 436,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 22,
                  "line": 436,
                  "offset": 5
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
                "start": {
                  "col": 17,
                  "line": 436,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java:327:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
          "spans": [
            {
              "end": {
                "col": 23,
                "line": 327,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
              "start": {
                "col": 21,
                "line": 327,
                "offset": 0
              }
            },
            {
              "end": {
                "col": 23,
                "line": 1401,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
              "start": {
                "col": 21,
                "line": 1401,
                "offset": 0
              }
            },
            {
              "end": {
                "col": 27,
                "line": 1609,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
              "start": {
                "col": 25,
                "line": 1609,
                "offset": 0
              }
            },
            {
              "end": {
                "col": 27,
                "line": 1616,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
              "start": {
                "col": 25,
                "line": 1616,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 23,
                  "line": 327,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
                "start": {
                  "col": 21,
                  "line": 327,
                  "offset": 0
                }
              },
              {
                "end": {
                  "col": 23,
                  "line": 1401,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
                "start": {
                  "col": 21,
                  "line": 1401,
                  "offset": 0
                }
              },
              {
                "end": {
                  "col": 27,
                  "line": 1609,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
                "start": {
                  "col": 25,
                  "line": 1609,
                  "offset": 0
                }
              },
              {
                "end": {
                  "col": 27,
                  "line": 1616,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
                "start": {
                  "col": 25,
                  "line": 1616,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java:135:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
          "spans": [
            {
              "end": {
                "col": 19,
                "line": 135,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
              "start": {
                "col": 17,
                "line": 135,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 19,
                  "line": 135,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
                "start": {
                  "col": 17,
                  "line": 135,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java:47:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 47,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
              "start": {
                "col": 9,
                "line": 47,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 11,
                  "line": 47,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
                "start": {
                  "col": 9,
                  "line": 47,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java:3329:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
          "spans": [
            {
              "end": {
                "col": 15,
                "line": 3329,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
              "start": {
                "col": 13,
                "line": 3329,
                "offset": 0
              }
            },
            {
              "end": {
                "col": 11,
                "line": 3437,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
              "start": {
                "col": 9,
                "line": 3437,
                "offset": 0
              }
            },
            {
              "end": {
                "col": 11,
                "line": 3759,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
              "start": {
                "col": 9,
                "line": 3759,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 15,
                  "line": 3329,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
                "start": {
                  "col": 13,
                  "line": 3329,
                  "offset": 0
                }
              },
              {
                "end": {
                  "col": 11,
                  "line": 3437,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
                "start": {
                  "col": 9,
                  "line": 3437,
                  "offset": 0
                }
              },
              {
                "end": {
                  "col": 11,
                  "line": 3759,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
                "start": {
                  "col": 9,
                  "line": 3759,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java:651:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 651,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
              "start": {
                "col": 9,
                "line": 651,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 11,
                  "line": 651,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
                "start": {
                  "col": 9,
                  "line": 651,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java:98:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 98,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
              "start": {
                "col": 9,
                "line": 98,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 11,
                  "line": 98,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
                "start": {
                  "col": 9,
                  "line": 98,
                  "offset": 0
                }
              }
            ]
          ]
        },
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java:295:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 295,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
              "start": {
                "col": 9,
                "line": 295,
                "offset": 0
              }
            }
          ],
          "type": [
            "PartialParsing",
            [
              {
                "end": {
                  "col": 11,
                  "line": 295,
                  "offset": 2
                },
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-1sif5bi4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
                "start": {
                  "col": 9,
                  "line": 295,
                  "offset": 0
                }
              }
            ]
          ]
        }
      ],
      "stage": "semgrep"
    }
  ],
  "scenario_id": "android.deeplink-webview",
  "schema_version": "coverage/v1",
  "scope": "DeepLink query parameter to WebView.loadUrl only",
  "stages": {
    "appshark": "complete",
    "jadx": "degraded",
    "manifest": "complete",
    "semgrep": "degraded"
  }
}
```
