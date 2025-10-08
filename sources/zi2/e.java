package zi2;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPMediaDecoderInfo;
import com.tencent.thumbplayer.core.common.TPMediaDecoderList;
import com.tencent.thumbplayer.core.common.TPPlayerDecoderCapability;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f445008a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f445009b;

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f445010c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f445011d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f445012e;

    static {
        e eVar = new e();
        f445008a = eVar;
        boolean z16 = false;
        f445009b = TPPlayerDecoderCapability.isHDRsupport(2, 0, 0);
        f445010c = TPPlayerDecoderCapability.isHDRsupport(0, 0, 0);
        f445011d = TPPlayerDecoderCapability.isHDRsupport(1, 0, 0);
        synchronized (eVar) {
            TPMediaDecoderInfo[] tPMediaDecoderInfos = TPMediaDecoderList.getTPMediaDecoderInfos(null);
            kotlin.jvm.internal.o.d(tPMediaDecoderInfos);
            int length = tPMediaDecoderInfos.length;
            int i16 = 0;
            loop0: while (true) {
                if (i16 >= length) {
                    break;
                }
                TPMediaDecoderInfo tPMediaDecoderInfo = tPMediaDecoderInfos[i16];
                if (TextUtils.equals(tPMediaDecoderInfo.getDecoderMimeType(), "video/hevc")) {
                    TPMediaDecoderInfo.DecoderProfileLevel[] profileLevels = tPMediaDecoderInfo.getProfileLevels();
                    kotlin.jvm.internal.o.d(profileLevels);
                    for (TPMediaDecoderInfo.DecoderProfileLevel decoderProfileLevel : profileLevels) {
                        if (decoderProfileLevel.profile == 2) {
                            z16 = true;
                            break loop0;
                        }
                    }
                }
                i16++;
            }
        }
        f445012e = z16;
        StringBuilder sb6 = new StringBuilder("isSupportDolbyVersion:");
        e eVar2 = f445008a;
        sb6.append(eVar2.a());
        sb6.append(" isSupportHDR10:");
        sb6.append(eVar2.b());
        sb6.append(" isSupportHDR10PLUS:");
        StringBuilder sb7 = new StringBuilder("isSupportHDR10PLUS:");
        boolean z17 = f445011d;
        sb7.append(z17);
        m2.j("HdrCapability", sb7.toString(), null);
        sb6.append(z17);
        sb6.append(" isSupportHDRHLG:");
        sb6.append(eVar2.c());
        m2.j("HdrCapability", sb6.toString(), null);
    }

    public final boolean a() {
        StringBuilder sb6 = new StringBuilder("isSupportDolbyVersion:");
        boolean z16 = f445009b;
        sb6.append(z16);
        m2.j("HdrCapability", sb6.toString(), null);
        return z16;
    }

    public final boolean b() {
        StringBuilder sb6 = new StringBuilder("isSupportHDR10:");
        boolean z16 = f445010c;
        sb6.append(z16);
        m2.j("HdrCapability", sb6.toString(), null);
        return z16;
    }

    public final boolean c() {
        StringBuilder sb6 = new StringBuilder("isSupportHDRHLG:");
        boolean z16 = f445012e;
        sb6.append(z16);
        m2.j("HdrCapability", sb6.toString(), null);
        return z16;
    }
}
