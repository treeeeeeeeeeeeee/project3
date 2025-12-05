# 天气查询示例项目

## 功能概述
- 参照课程配图搭建天气主界面，展示城市、实时天气、温度以及未来多日预报列表。
- `WeatherRepository` 使用 Retrofit + OkHttp 请求高德天气接口 `https://restapi.amap.com/v3/weather/weatherInfo`，通过 `BuildConfig.GAODE_API_KEY`（已配置为 `0270af501f2c143b3ac0dffbdbd6623c`）完成鉴权。
- `MainActivity` 监听 `WeatherViewModel` 暴露的 `LiveData<WeatherUiState>`，根据加载/成功/失败状态切换界面、Toast 提示与下拉刷新。

## 运行方式
1. **Android Studio**：同步 Gradle → 连接真机或启动模拟器 → 点击 Run。
2. **命令行（PowerShell）**：
   ```powershell
   cd D:\app\Android_Studio_Project\project3.2
   .\gradlew clean
   .\gradlew assembleDebug
   .\gradlew installDebug
   ```
3. 安装后首次启动会自动以广州（adcode `440100`）拉取实时天气，下拉即可刷新。

## 常见问题与排查
- **界面无数据/提示“当前天气数据为空”**：
  - 浏览器访问 `https://restapi.amap.com/v3/weather/weatherInfo?city=440100&extensions=base&key=0270af501f2c143b3ac0dffbdbd6623c`，确认 `lives` 是否有数据。
  - 检查高德控制台：API Key 是否启用、配额是否耗尽、是否配置了包名/IP 白名单并与应用签名匹配。
  - 确认运行设备网络可用、未被代理或防火墙拦截。
- **完全无法请求**：确认 `AndroidManifest.xml` 中已含 `INTERNET` 与 `ACCESS_NETWORK_STATE` 权限（当前工程已配置）。

## 后续可拓展方向
1. 支持城市搜索或定位自动切换。
2. 增加请求重试与错误文案优化。
3. 缓存最近一次天气数据，在离线场景显示上次结果。

