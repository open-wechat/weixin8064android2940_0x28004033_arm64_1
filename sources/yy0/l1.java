package yy0;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import tq4.lf;

/* loaded from: classes11.dex */
public abstract class l1 {
    public static boolean a(int i16, byte[] bArr, int i17) {
        if (bArr == null || bArr.length < i17 + 4) {
            return false;
        }
        bArr[i17] = (byte) ((i16 >> 24) & 255);
        bArr[i17 + 1] = (byte) ((i16 >> 16) & 255);
        bArr[i17 + 2] = (byte) ((i16 >> 8) & 255);
        bArr[i17 + 3] = (byte) (i16 & 255);
        return true;
    }

    public static boolean b(byte[] bArr, String str, String str2, int i16) throws Throwable {
        if (x8.M0(bArr)) {
            m2.e("MicroMsg.StackReportUploader", "read file failed:%s", str);
            return false;
        }
        if (bArr.length > 128000) {
            m2.e("MicroMsg.StackReportUploader", "file :%s data len error:%d", str, Integer.valueOf(bArr.length));
            return false;
        }
        int length = bArr.length;
        String lowerCase = rj.k.g(String.format("weixin#$()%d%d", Integer.valueOf(lf.f366626g), Integer.valueOf(length)).getBytes()).toLowerCase();
        byte[] bArrA = rj.y.a(bArr);
        if (x8.M0(bArrA)) {
            m2.e("MicroMsg.StackReportUploader", "zip data failed file:%s", str);
            return false;
        }
        PByteArray pByteArray = new PByteArray();
        rj.d.b(pByteArray, bArrA, lowerCase.getBytes());
        byte[] bArr2 = pByteArray.value;
        if (x8.M0(bArr2)) {
            m2.e("MicroMsg.StackReportUploader", "encrypt data failed file:%s", str);
        }
        String str3 = "https://" + a3.f181960a.getSharedPreferences("system_config_prefs", 0).getString("support.weixin.qq.com", "support.weixin.qq.com");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str3 + "/cgi-bin/mmsupport-bin/stackreport?version=");
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(Integer.toHexString(lf.f366626g));
        stringBuffer.append(sb6.toString());
        stringBuffer.append("&devicetype=");
        stringBuffer.append(vn.q.f384892a);
        stringBuffer.append("&filelength=");
        stringBuffer.append(length);
        stringBuffer.append("&sum=");
        stringBuffer.append(lowerCase);
        stringBuffer.append("&reporttype=");
        stringBuffer.append(i16);
        stringBuffer.append("&reportvalue=");
        stringBuffer.append("" + System.currentTimeMillis() + ".0.1");
        if (str2 != null && !str2.equals("")) {
            stringBuffer.append("&username=");
            stringBuffer.append(str2);
        }
        DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
        HttpPost httpPost = new HttpPost(stringBuffer.toString());
        try {
            ByteArrayEntity byteArrayEntity = new ByteArrayEntity(bArr2);
            byteArrayEntity.setContentType("binary/octet-stream");
            httpPost.setEntity(byteArrayEntity);
            HttpResponse httpResponseExecute = defaultHttpClient.execute(httpPost);
            if (httpResponseExecute == null || httpResponseExecute.getStatusLine() == null) {
                m2.e("MicroMsg.StackReportUploader", "execute http failed resp null", null);
                return false;
            }
            if (httpResponseExecute.getStatusLine().getStatusCode() == 200) {
                return true;
            }
            m2.e("MicroMsg.StackReportUploader", "error response code:%d ", Integer.valueOf(httpResponseExecute.getStatusLine().getStatusCode()));
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.StackReportUploader", "exception:%s", c4.c(e16));
            e16.getMessage();
            return false;
        }
    }
}
