package zc1;

import com.tencent.mm.plugin.appbrand.zlib_ng_jni.CRC32JNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes.dex */
public abstract class j {
    public static final long a(String str) {
        x1 x1VarM;
        long j16 = 0;
        if (str != null) {
            if (!(str.length() == 0)) {
                z7 z7VarA = z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int[] iArr = {0};
                long jCrc32 = CRC32JNI.crc32(str, iArr);
                if (iArr[0] != 0) {
                    m2.e("MicroMsg.ChecksumUtil", "crc32 failed, errno: " + iArr[0], null);
                    return 0L;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String strSubstring = z7VarA.f199965f;
                int iLastIndexOf = strSubstring.lastIndexOf("/");
                if (iLastIndexOf >= 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf + 1);
                }
                Long lValueOf = Long.valueOf(jCrc32);
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                    j16 = x1VarM.f199919c;
                }
                m2.j("MicroMsg.ChecksumUtil", "crc32: file(%s), checksum(%d), size(%.2f)KB, cost(%d)ms", strSubstring, lValueOf, Double.valueOf(j16 / 1024.0d), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                return jCrc32;
            }
        }
        return 0L;
    }
}
