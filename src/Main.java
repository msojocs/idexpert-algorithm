import utils.DigestUtils;
import utils.HexUtils;

import java.nio.charset.StandardCharsets;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /**
         * 操作步骤：
         * 1. 使用idexpert扫描二维码注册设备
         * 2. 将界面的设备ID填入deviceId，去掉连字符
         * 3. 使用微信扫描二维码获取json数据，将ik复制出来，填到下方ik中
         */
        // 去掉连字符
        String deviceId = "";
        // 二维码内容
        String ik = "";
        String ikData = HexUtils.bytesToHex(DigestUtils.SHA(ik.getBytes(), 256));
        String deviceData = HexUtils.bytesToHex(DigestUtils.SHA(deviceId.getBytes(StandardCharsets.UTF_8), 256));
        String pushKeyFirst = ikData.substring(0, 32);
        String pushKeySecond = deviceData.substring(0, 32);
        System.out.println(pushKeyFirst);
        System.out.println(pushKeySecond);
        String otpKey = pushKeyFirst +  pushKeySecond;
        System.out.println(otpKey);
        /**
         * 1. 将hex转成base32 -> https://cryptii.com/pipes/hex-to-base32
         * 2. 在手机Auth（F2A）应用程序中添加
         * 3. 粘贴base32字符串到“密钥”
         * 4. 类型TOTP
         * 5. 哈希函数SHA256
         * */
    }

}