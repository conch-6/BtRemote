# BT Remote

<div align="center"><img src="assets/icon_round.png" width="192" /></div>

<div align="center"><h4>将您的智能手机变为蓝牙遥控器，轻松导航和操作您的 Android TV 设备。</h4></div>

新增触摸板全屏化、滚轮模式、投屏、横屏全屏适配；已合并上游 1.14.0，应用包名已更改。

本项目复刻自原仓库 [BT Remote（GitLab: Atharok/BtRemote）](https://gitlab.com/Atharok/BtRemote)，在此感谢原作者。

你可以直接从 [GitHub](https://github.com/conch-6/BtRemote/releases/tag/1.14.2) 下载 APK 文件。

[中文](README.md) | [English](README.en.md)

[![License: GPLv3](https://img.shields.io/badge/License-GPLv3-blue)](https://www.gnu.org/licenses/gpl-3.0)

## 功能

- 通过蓝牙连接进行无线控制。
- 包含遥控设备所需的所有按键。
- 支持集成的鼠标和键盘功能。
- 触摸板全屏化，操作区域更大。
- 滚轮模式可切换：平滑模式（在滚动区滑动连续滚动）/ 按键模式（长按上、下逐级滚动）。
- 支持 DLNA/UPnP 投屏。
- 全屏模式支持横屏，导航区铺满整屏。
- 借助 HID 协议，无需在 Android TV 设备上安装额外应用。
- 现代化且响应式的用户界面。
- 使用 Kotlin、Jetpack Compose 和 Material 3 开发。
- 注重隐私，不收集任何数据（已禁用网络权限）。
- 无广告。
- 开源。

## 截图

<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/01.png" width="192" />
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/02.png" width="192" />
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/04.png" width="192" />
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/05.png" width="192" />
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/07.png" width="384" />
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/08.png" width="384" />

## 贡献

如果你想翻译这个应用，请使用 [Weblate on Codeberg](https://translate.codeberg.org/projects/btremote/) 或提交合并请求。如有任何关于贡献或翻译的问题，欢迎提交 issue 或通过[电子邮件](mailto:atharok@duck.com)联系原开发者。

## 许可

代码采用 [GPLv3](https://www.gnu.org/licenses/gpl-3.0) 许可。

依赖：

- [Core KTX](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Activity Compose](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Compose BOM](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Compose UI](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Compose UI Graphics](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Compose Material 3](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Compose Material Icons Extended](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Lifecycle Runtime Compose](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Navigation Compose](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [DataStore Preferences](https://github.com/androidx/androidx) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Koin AndroidX Compose](https://github.com/InsertKoinIO/koin) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
- [Kotlin Serialization](https://github.com/Kotlin/kotlinx.serialization) 采用 [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
