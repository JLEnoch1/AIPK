# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T161846+0800`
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
        "\nINFO  - progress: 4023 of 17355 (23%)\nINFO  - progress: 4525 of 17355 (26%)\nINFO  - progress: 5105 of 17355 (29%)\nINFO  - progress: 5621 of 17355 (32%)\nINFO  - progress: 6099 of 17355 (35%)\nINFO  - progress: 6694 of 17355 (38%)\nINFO  - progress: 7133 of 17355 (41%)\nINFO  - progress: 7566 of 17355 (43%)\nINFO  - progress: 7844 of 17355 (45%)\nINFO  - progress: 8132 of 17355 (46%)\nINFO  - progress: 8507 of 17355 (49%)\nINFO  - progress: 8747 of 17355 (50%)\nINFO  - progress: 9017 of 17355 (51%)\nINFO  - progress: 9698 of 17355 (55%)\nINFO  - progress: 10075 of 17355 (58%)\nINFO  - progress: 10353 of 17355 (59%)\nINFO  - progress: 10526 of 17355 (60%)\nINFO  - progress: 10845 of 17355 (62%)\nINFO  - progress: 11071 of 17355 (63%)\nINFO  - progress: 11262 of 17355 (64%)\nINFO  - progress: 11388 of 17355 (65%)\nINFO  - progress: 11692 of 17355 (67%)\nINFO  - progress: 11880 of 17355 (68%)\nINFO  - progress: 12220 of 17355 (70%)\nINFO  - progress: 12437 of 17355 (71%)\nINFO  - progress: 12585 of 17355 (72%)\nINFO  - progress: 12820 of 17355 (73%)\nINFO  - progress: 13212 of 17355 (76%)\nINFO  - progress: 13453 of 17355 (77%)\nINFO  - progress: 13573 of 17355 (78%)\nINFO  - progress: 13835 of 17355 (79%)\nINFO  - progress: 14135 of 17355 (81%)\nINFO  - progress: 14289 of 17355 (82%)\nINFO  - progress: 14537 of 17355 (83%)\nINFO  - progress: 14788 of 17355 (85%)\nINFO  - progress: 15033 of 17355 (86%)\nINFO  - progress: 15358 of 17355 (88%)\nINFO  - progress: 15550 of 17355 (89%)\nINFO  - progress: 15848 of 17355 (91%)\nINFO  - progress: 15959 of 17355 (91%)\nINFO  - progress: 16305 of 17355 (93%)\nINFO  - progress: 16395 of 17355 (94%)\nINFO  - progress: 16546 of 17355 (95%)\nINFO  - progress: 16627 of 17355 (95%)\nINFO  - progress: 16778 of 17355 (96%)\nINFO  - progress: 16868 of 17355 (97%)\nINFO  - progress: 17003 of 17355 (97%)\nINFO  - progress: 17176 of 17355 (98%)\nINFO  - progress: 17335 of 17355 (99%)\n                                                             \nERROR - finished with errors, count: 85\n"
      ],
      "stage": "jadx"
    },
    {
      "errors": [
        {
          "code": 3,
          "level": "warn",
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java:267:\n `super()` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
          "spans": [
            {
              "end": {
                "col": 28,
                "line": 267,
                "offset": 7
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/Fragment.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java:585:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 585,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/androidx/fragment/app/FragmentManager.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java:124:\n `super` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
          "spans": [
            {
              "end": {
                "col": 38,
                "line": 124,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/SchemaActivity.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:436:\n `super` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
          "spans": [
            {
              "end": {
                "col": 22,
                "line": 436,
                "offset": 5
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java:327:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
          "spans": [
            {
              "end": {
                "col": 23,
                "line": 327,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/baidu/location/h/g.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java:135:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
          "spans": [
            {
              "end": {
                "col": 19,
                "line": 135,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/icinfo/fastjson/serializer/MiscCodec.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java:47:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 47,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/netease/nimlib/d/a.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java:3329:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
          "spans": [
            {
              "end": {
                "col": 15,
                "line": 3329,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/uc/crashsdk/e.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java:651:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 651,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/umeng/umcrash/UMCrash.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java:98:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 98,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/com/yalantis/ucrop/util/FileUtils.java",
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
          "message": "Syntax error at line /private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java:295:\n `??` was unexpected",
          "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
          "spans": [
            {
              "end": {
                "col": 11,
                "line": 295,
                "offset": 2
              },
              "file": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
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
                "path": "/private/var/folders/8t/1yhb9k1n4lg3drwkzf708fwm0000gn/T/ampkit-cold-4-y_4solqn/jadx/b015a54963e94509d1d2/sources/defpackage/cv2.java",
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
