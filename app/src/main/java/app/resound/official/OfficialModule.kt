package app.resound.official

import app.resound.ResoundApp

/**
 * 声声个人版不接入涛声官方付费服务（积分购买、官方整理 / 问问 / 云端转写）。
 * 不发现服务端、不注册设备、不发起官方 API 请求。
 * 整理、问问和转写请使用本机模型，或用户自己配置的密钥 / 局域网模型。
 */
internal fun ResoundApp.installOfficialModule() = Unit
