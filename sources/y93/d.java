package y93;

import android.text.TextUtils;
import com.tencent.mm.plugin.music.model.cache.ipc.n;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.BitSet;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: a */
    public BitSet f433242a = new BitSet();

    /* renamed from: b */
    public long f433243b = -1;

    /* renamed from: c */
    public int f433244c = 0;

    /* renamed from: d */
    public String f433245d = "";

    /* renamed from: e */
    public final String f433246e;

    public d(String str) {
        this.f433246e = str;
    }

    public void a() {
        m2.j("MicroMsg.Music.IndexBitMgr", "clearCache", null);
        this.f433242a = new BitSet(this.f433244c);
        e(0);
        if (TextUtils.isEmpty(this.f433245d)) {
            return;
        }
        e.g(this.f433245d, null);
    }

    public int b(int i16) {
        if (i16 <= this.f433243b) {
            return i16 / 8192;
        }
        m2.e("MicroMsg.Music.IndexBitMgr", "getIndex, offset is invalid, offset:%d, fileLength:%d", Integer.valueOf(i16), Long.valueOf(this.f433243b));
        return 0;
    }

    public int[] c(int i16, int i17) {
        if (i16 >= 0 && i17 >= 0) {
            long j16 = i16;
            long j17 = this.f433243b;
            if (j16 <= j17) {
                int i18 = i16 + i17;
                long j18 = i18;
                if (j18 <= j17) {
                    int[] iArr = {-1, -1};
                    int iB = b(i16);
                    int iB2 = b(i18);
                    int i19 = iB;
                    while (i19 <= iB2) {
                        int i26 = i19 + 1;
                        int i27 = i26 * 8192;
                        if (i19 * 8192 >= i16 && i27 <= i18) {
                            if (iArr[0] == -1) {
                                iArr[0] = i19;
                            }
                            if (iArr[0] > i19) {
                                iArr[0] = i19;
                            }
                            if (iArr[1] == -1) {
                                iArr[1] = i19;
                            }
                            if (iArr[1] < i19) {
                                iArr[1] = i19;
                            }
                        }
                        i19 = i26;
                    }
                    if (j18 == this.f433243b && ((iB2 == 0 && i16 == 0) || (iB2 > 0 && i16 <= iB2 * 8192))) {
                        m2.j("MicroMsg.Music.IndexBitMgr", "write to file end!", null);
                        iArr[0] = iB;
                        iArr[1] = iB2;
                    }
                    return iArr;
                }
            }
        }
        m2.j("MicroMsg.Music.IndexBitMgr", "getWriteBuffIndexRange offset %d, size %d, fileLength %d", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(this.f433243b));
        m2.e("MicroMsg.Music.IndexBitMgr", "getWriteBuffRange invalid parameter!", null);
        return null;
    }

    public void d() {
        boolean z16 = false;
        if (!TextUtils.isEmpty(this.f433245d)) {
            BitSet bitSet = this.f433242a;
            byte[] bArr = new byte[bitSet.size() / 8];
            for (int i16 = 0; i16 < bitSet.size(); i16++) {
                int i17 = i16 / 8;
                bArr[i17] = (byte) (((bitSet.get(i16) ? 1 : 0) << (7 - (i16 % 8))) | bArr[i17]);
            }
            e.g(this.f433245d, bArr);
        }
        this.f433242a.toString();
        m2.j("MicroMsg.Music.IndexBitMgr", "saveBitCache bitSet count %d, cardinality:" + this.f433244c + "," + this.f433242a.cardinality(), null);
        m2.j("MicroMsg.Music.IndexBitMgr", "isCacheComplete, count:%d, cardinality:%d", Integer.valueOf(this.f433244c), Integer.valueOf(this.f433242a.cardinality()));
        int i18 = this.f433244c;
        if (i18 > 0 && i18 == this.f433242a.cardinality()) {
            z16 = true;
        }
        if (z16) {
            e(1);
        }
    }

    public void e(int i16) {
        m2.j("MicroMsg.Music.IndexBitMgr", "setFileCacheComplete %d", Integer.valueOf(i16));
        if (TextUtils.isEmpty(this.f433245d)) {
            return;
        }
        String str = this.f433245d;
        if (e.d()) {
            ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
            n.j(str, i16);
        }
    }
}
