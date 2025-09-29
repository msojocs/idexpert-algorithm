# IdExpert软件 OTP生成算法

分析文章：https://www.jysafe.cn/4906.air

## 应用信息

官网：https://www.changingtec.com/idexpert.html

应用地址：https://play.google.com/store/apps/details?id=com.changingtec.idexpert

## 说明

该应用注册的OTP默认无法转移，但通过逆向分析可以得到OTP密钥生成算法；

根据算法得到对应的密钥，在将密钥填入第三方APP或保存，可以方便转移，避免丢失。

## 大致流程

1. `A站点` 登录需要OTP，`A站点`会提供一个二维码供扫描，文本内容形式如下：
    ```json
    {
        "url": "https://pushgateway4.changingtec.com:18443/RegisterGateway/GatewayServlet",
        "account": "",
        "sn": "",
        "registerId": "",
        "ik": "xxxx",
        "fidoMode": -1
    }
    ```
2. 用户使用idexpert应用扫描该二维码，该应用会将设备ID绑定至 `A站点` 服务器
3. 绑定后，用户端idexpert应用根据 `ik` 与 `设备ID` 通过算法生成OTP密钥，再生成OTP数字
4. 用户登录时，服务端同样根 `ik` 与 `据绑定的设备ID` 通过算法生成OTP密钥，再生成OTP数字
5. 服务端与用户提交OTP数字进行比较
