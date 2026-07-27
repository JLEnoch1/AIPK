# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T160916+0800`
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
        "%)\nINFO  - progress: 1947 of 17355 (11%)\nINFO  - progress: 2555 of 17355 (14%)\nINFO  - progress: 3393 of 17355 (19%)\nINFO  - progress: 3908 of 17355 (22%)\nINFO  - progress: 4481 of 17355 (25%)\nINFO  - progress: 4928 of 17355 (28%)\nINFO  - progress: 5494 of 17355 (31%)\nINFO  - progress: 5875 of 17355 (33%)\nINFO  - progress: 6375 of 17355 (36%)\nINFO  - progress: 7075 of 17355 (40%)\nINFO  - progress: 7491 of 17355 (43%)\nINFO  - progress: 7920 of 17355 (45%)\nINFO  - progress: 8194 of 17355 (47%)\nINFO  - progress: 8702 of 17355 (50%)\nINFO  - progress: 8963 of 17355 (51%)\nINFO  - progress: 9318 of 17355 (53%)\nINFO  - progress: 10073 of 17355 (58%)\nINFO  - progress: 10330 of 17355 (59%)\nINFO  - progress: 10553 of 17355 (60%)\nINFO  - progress: 10732 of 17355 (61%)\nINFO  - progress: 10984 of 17355 (63%)\nINFO  - progress: 11213 of 17355 (64%)\nINFO  - progress: 11383 of 17355 (65%)\nINFO  - progress: 11586 of 17355 (66%)\nINFO  - progress: 11879 of 17355 (68%)\nINFO  - progress: 12307 of 17355 (70%)\nINFO  - progress: 12674 of 17355 (73%)\nINFO  - progress: 12877 of 17355 (74%)\nINFO  - progress: 13142 of 17355 (75%)\nINFO  - progress: 13398 of 17355 (77%)\nINFO  - progress: 13645 of 17355 (78%)\nINFO  - progress: 13819 of 17355 (79%)\nINFO  - progress: 14084 of 17355 (81%)\nINFO  - progress: 14403 of 17355 (82%)\nINFO  - progress: 14611 of 17355 (84%)\nINFO  - progress: 14951 of 17355 (86%)\nINFO  - progress: 15152 of 17355 (87%)\nINFO  - progress: 15427 of 17355 (88%)\nINFO  - progress: 15675 of 17355 (90%)\nINFO  - progress: 15845 of 17355 (91%)\nINFO  - progress: 16229 of 17355 (93%)\nINFO  - progress: 16332 of 17355 (94%)\nINFO  - progress: 16468 of 17355 (94%)\nINFO  - progress: 16614 of 17355 (95%)\nINFO  - progress: 16715 of 17355 (96%)\nINFO  - progress: 16781 of 17355 (96%)\nINFO  - progress: 16944 of 17355 (97%)\nINFO  - progress: 17095 of 17355 (98%)\nINFO  - progress: 17315 of 17355 (99%)\n                                                             \nERROR - finished with errors, count: 85\n"
      ],
      "stage": "jadx"
    },
    {
      "errors": [
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java:267:\n `super()` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
          "spans": [
            {
              "end": {
                "col": 28,
                "line": 267,
                "offset": 7
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java:585:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 585,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java:124:\n `super` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
          "spans": [
            {
              "end": {
                "col": 38,
                "line": 124,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:436:\n `super` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
          "spans": [
            {
              "end": {
                "col": 22,
                "line": 436,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java:327:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
          "spans": [
            {
              "end": {
                "col": 23,
                "line": 327,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java:135:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
          "spans": [
            {
              "end": {
                "col": 19,
                "line": 135,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java:47:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 47,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java:3329:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
          "spans": [
            {
              "end": {
                "col": 15,
                "line": 3329,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java:651:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 651,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java:98:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 98,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java:295:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 295,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-1-ui3l8d_4/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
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
