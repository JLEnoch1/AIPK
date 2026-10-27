// 夹具 B 合成应用（docs/design-baseline-fixture-b.md §2/§11）。
//
// dio 依赖必须被真实 import + 构造：AOT 编译进 libapp.so 才会泄漏
// pub-cache 路径（pub_deps 面恢复源码 → 3.7.1 正面命中的前置链）。
// 应用自身代码不种任何敏感日志/crypto marker 字段（3.3.1 负面-安全约束）。
import 'package:dio/dio.dart';
import 'package:flutter/material.dart';

void main() => runApp(const FixtureBApp());

class FixtureBApp extends StatefulWidget {
  const FixtureBApp({super.key});

  @override
  State<FixtureBApp> createState() => _FixtureBAppState();
}

class _FixtureBAppState extends State<FixtureBApp> {
  // 构造即触发 dio 及其传递依赖进入 AOT 快照（不发真实请求）。
  late final Dio _client = Dio(BaseOptions(
    baseUrl: 'https://api.example.com',
    connectTimeout: const Duration(seconds: 5),
  ));

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'fixture_b',
      home: Scaffold(
        body: Center(child: Text('fixture_b ${_client.hashCode}')),
      ),
    );
  }
}
