package zv3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import bv3.m;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import mx3.k1;
import rd5.t0;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a */
    public int f447652a;

    /* renamed from: b */
    public int f447653b;

    /* renamed from: c */
    public int f447654c;

    /* renamed from: d */
    public int f447655d;

    /* renamed from: e */
    public float f447656e;

    /* renamed from: f */
    public float f447657f;

    /* renamed from: g */
    public float f447658g;

    /* renamed from: h */
    public int f447659h;

    /* renamed from: i */
    public float f447660i;

    @k1(resType = 2)
    public String imgUrl;

    /* renamed from: j */
    public float f447661j;

    /* renamed from: k */
    public int f447662k;

    /* renamed from: l */
    public int f447663l;

    /* renamed from: m */
    public float f447664m;

    /* renamed from: n */
    public float f447665n;

    /* renamed from: o */
    public float f447666o;

    /* renamed from: p */
    public Bitmap f447667p;

    /* renamed from: q */
    public boolean f447668q = false;

    public static f b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        String str2 = (String) map.get(str + ".imgUrl");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        int iD1 = x8.D1((String) map.get(str + ".imgW"), 0);
        int iD12 = x8.D1((String) map.get(str + ".imgH"), 0);
        if (TextUtils.isEmpty(str2) || iD1 == 0 || iD12 == 0) {
            m2.e("ParticleAnimConfig", "parseFromXml err, w=" + iD1 + ", h=" + iD12 + ", url=" + str2, null);
            SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
            return null;
        }
        f fVar = new f();
        fVar.imgUrl = str2;
        fVar.f447653b = iD1;
        fVar.f447652a = iD12;
        fVar.f447654c = x8.D1((String) map.get(str + ".animCountMax"), 0);
        fVar.f447655d = x8.D1((String) map.get(str + ".animPerSecond"), 0);
        fVar.f447656e = x8.B1((String) map.get(str + ".scaleInitMin"));
        fVar.f447657f = x8.B1((String) map.get(str + ".scaleInitMax"));
        fVar.f447658g = x8.B1((String) map.get(str + ".scaleTarget"));
        fVar.f447659h = x8.D1((String) map.get(str + ".scaleDuration"), 0);
        fVar.f447660i = x8.B1((String) map.get(str + ".alphaInitMin"));
        fVar.f447661j = x8.B1((String) map.get(str + ".alphaInitMax"));
        fVar.f447662k = x8.D1((String) map.get(str + ".fadeOutDuration"), 0);
        fVar.f447663l = x8.D1((String) map.get(str + ".fadeOutDelay"), 0);
        fVar.f447664m = x8.B1((String) map.get(str + ".speedMin"));
        fVar.f447665n = x8.B1((String) map.get(str + ".speedMax"));
        fVar.f447666o = x8.B1((String) map.get(str + ".fillFactor"));
        StringBuilder sb6 = new StringBuilder("parseCfg=");
        sb6.append(fVar);
        m2.j("ParticleAnimConfig", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        return fVar;
    }

    public Bitmap a() {
        SnsMethodCalculate.markStartTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        if (TextUtils.isEmpty(this.imgUrl)) {
            SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
            return null;
        }
        Bitmap bitmap = this.f447667p;
        if (bitmap != null) {
            SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
            return bitmap;
        }
        String strE = m.e(this.imgUrl);
        if (TextUtils.isEmpty(strE) || !w6.k(strE)) {
            m2.j("ParticleAnimConfig", "no cache, try download, hash=" + hashCode() + ", isDownloading=" + this.f447668q + ", url=" + this.imgUrl, null);
            if (!this.f447668q) {
                this.f447668q = true;
                m.d(this.imgUrl, new e(this));
            }
        } else {
            m2.j("ParticleAnimConfig", "hit local cache, hash=" + hashCode(), null);
            ((t0) t0.f344539d).g(new c(this, strE));
        }
        Bitmap bitmap2 = this.f447667p;
        SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        return bitmap2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        String str = "{imgUrl=" + this.imgUrl + ", imgH=" + this.f447652a + ", imgW=" + this.f447653b + ", animCountMax=" + this.f447654c + ", animPerSecond=" + this.f447655d + ", scaleInitMin=" + this.f447656e + ", scaleInitMax=" + this.f447657f + ", scaleTarget=" + this.f447658g + ", scaleDuration=" + this.f447659h + ", alphaInitMin=" + this.f447660i + ", alphaInitMax=" + this.f447661j + ", fadoutDuration=" + this.f447662k + ", fadoutDelay=" + this.f447663l + ", speedMin=" + this.f447664m + ", speedMax=" + this.f447665n + ", fillFactor=" + this.f447666o + '}';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        return str;
    }
}
