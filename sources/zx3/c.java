package zx3;

import com.tencent.mm.plugin.sns.storage.p0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.Map;
import mx3.k1;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a */
    public String f447914a;

    @k1
    public b attractingAnimationInfo;

    /* renamed from: b */
    public String f447915b;

    /* renamed from: c */
    public String f447916c;

    @k1(resType = 2)
    public String cheerIcon;

    @k1(resType = 2)
    public String cheerIconDark;

    /* renamed from: d */
    public String f447917d;

    /* renamed from: e */
    public String f447918e;

    /* renamed from: f */
    public String f447919f;

    /* renamed from: g */
    public String f447920g;

    /* renamed from: h */
    public String f447921h;

    /* renamed from: i */
    public String f447922i;

    /* renamed from: j */
    public String f447923j;

    /* renamed from: k */
    public boolean f447924k = false;

    /* renamed from: l */
    public n f447925l;

    @k1(resType = 2)
    public String likedIcon;

    @k1(resType = 2)
    public String likedIconDark;

    /* renamed from: m */
    public p f447926m;

    /* renamed from: n */
    public a f447927n;

    @k1(resType = 3)
    public String pagAnimationUrl;

    public static c c(Map map, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int iD1;
        String str11;
        String str12;
        float fB1;
        String str13;
        String str14;
        String str15;
        String str16;
        boolean z16;
        boolean z17;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28 = "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo";
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
        if (bv3.b0.c(map) || x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            return null;
        }
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            return null;
        }
        try {
            str3 = (String) map.get(str + ".cheerIcon");
            if (str3 == null) {
                str3 = "";
            }
            String str29 = (String) map.get(str + ".cheerIconDark");
            str4 = str29 == null ? "" : str29;
            String str30 = (String) map.get(str + ".cheerText.zh");
            str5 = str30 == null ? "" : str30;
            String str31 = (String) map.get(str + ".cheerText.tw");
            str6 = str31 == null ? "" : str31;
            String str32 = (String) map.get(str + ".cheerText.en");
            str7 = str32 == null ? "" : str32;
            String str33 = (String) map.get(str + ".cheerFinishText.zh");
            String str34 = str33 == null ? "" : str33;
            String str35 = (String) map.get(str + ".cheerFinishText.tw");
            String str36 = str35 == null ? "" : str35;
            String str37 = (String) map.get(str + ".cheerFinishText.en");
            String str38 = str37 == null ? "" : str37;
            String str39 = (String) map.get(str + ".commentText.zh");
            String str40 = str39 == null ? "" : str39;
            str8 = (String) map.get(str + ".commentText.tw");
            if (str8 == null) {
                str8 = "";
            }
            str9 = (String) map.get(str + ".commentText.en");
            if (str9 == null) {
                str9 = "";
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            str10 = str40;
            sb6.append(".attractingAnimation.interval");
            iD1 = x8.D1((String) map.get(sb6.toString()), 0);
            String str41 = (String) map.get(str + ".attractingAnimation.pagUrl");
            String str42 = str41 == null ? "" : str41;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            str11 = str42;
            sb7.append(".attractingAnimation.pagMD5");
            String str43 = (String) map.get(sb7.toString());
            String str44 = str43 == null ? "" : str43;
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            str12 = str44;
            sb8.append(".attractingAnimation.offsetY");
            fB1 = x8.B1((String) map.get(sb8.toString()));
            String str45 = (String) map.get(str + ".attractingAnimation.iconPagUrl");
            String str46 = str45 == null ? "" : str45;
            StringBuilder sb9 = new StringBuilder();
            sb9.append(str);
            str13 = str46;
            sb9.append(".attractingAnimation.iconPagMD5");
            String str47 = (String) map.get(sb9.toString());
            String str48 = str47 == null ? "" : str47;
            StringBuilder sb10 = new StringBuilder();
            sb10.append(str);
            str14 = str48;
            sb10.append(".attractingAnimation.iconPagDarkUrl");
            String str49 = (String) map.get(sb10.toString());
            str15 = str49 == null ? "" : str49;
            String str50 = (String) map.get(str + ".attractingAnimation.iconPagDarkMD5");
            str16 = str50 == null ? "" : str50;
            StringBuilder sb11 = new StringBuilder();
            sb11.append(str);
            sb11.append(".notShowPag");
            z16 = x8.D1((String) map.get(sb11.toString()), 0) == 1;
            z17 = false;
            str17 = str38;
            str18 = str36;
            str19 = str34;
            str20 = str7;
            str21 = str6;
            str22 = str5;
            str23 = str4;
            try {
                str24 = str + ".fireworkCheerInfo";
                str25 = str + ".patInfo";
            } catch (Throwable th6) {
                th = th6;
                str2 = "parse";
                str28 = "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo";
            }
        } catch (Throwable th7) {
            th = th7;
            str2 = "parse";
        }
        if (!(!x8.N0(str3, str4, str5, str6, str7, str19, str18, str17, str10, str8, str9)) && !map.containsKey(str24)) {
            str2 = "parse";
            str28 = "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo";
            SnsMethodCalculate.markEndTimeMs(str2, str28);
            return null;
        }
        c cVar = new c();
        cVar.cheerIcon = str3;
        cVar.cheerIconDark = str23;
        cVar.f447914a = str22;
        cVar.f447915b = str21;
        cVar.f447916c = str20;
        cVar.f447917d = str19;
        cVar.f447918e = str18;
        cVar.f447919f = str17;
        cVar.f447920g = str10;
        cVar.f447921h = str8;
        cVar.f447922i = str9;
        String str51 = (String) map.get(str + ".likedIcon");
        if (str51 == null) {
            str51 = str3;
        }
        cVar.likedIcon = str51;
        String str52 = (String) map.get(str + ".likedIconDark");
        if (str52 != null) {
            str3 = str52;
        }
        cVar.likedIconDark = str3;
        str28 = "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo";
        try {
            SnsMethodCalculate.markStartTimeMs("isAttractingAnimationInfoValid", str28);
            if (iD1 >= 1000) {
                str26 = str11;
                str27 = str12;
                if (!x8.N0(str26, str27)) {
                    z17 = true;
                }
            } else {
                str26 = str11;
                str27 = str12;
            }
            SnsMethodCalculate.markEndTimeMs("isAttractingAnimationInfoValid", str28);
            if (z17) {
                b bVar = new b();
                cVar.attractingAnimationInfo = bVar;
                bVar.f447908a = iD1;
                bVar.pagUrl = str26;
                bVar.f447909b = str27;
                bVar.f447910c = fB1;
                String str53 = str13;
                bVar.iconPagUrl = str53;
                String str54 = str14;
                bVar.f447911d = str54;
                if (!x8.K0(str15)) {
                    str53 = str15;
                }
                bVar.iconPagDarkUrl = str53;
                b bVar2 = cVar.attractingAnimationInfo;
                if (!x8.K0(str16)) {
                    str54 = str16;
                }
                bVar2.f447912e = str54;
            }
            String str55 = (String) map.get(str + ".pagAnimationUrl");
            if (str55 == null) {
                str55 = "";
            }
            cVar.pagAnimationUrl = str55;
            String str56 = (String) map.get(str + ".pagAnimationMD5");
            cVar.f447923j = str56 == null ? "" : str56;
            cVar.f447924k = z16;
            String str57 = str + ".continuousLikeInfo";
            if (map.containsKey(str57)) {
                cVar.f447925l = n.d(map, str57);
            }
            if (map.containsKey(str24)) {
                cVar.f447926m = p.m(map, str24);
            }
            if (map.containsKey(str25)) {
                cVar.f447927n = a.c(map, str25);
            }
            SnsMethodCalculate.markEndTimeMs("parse", str28);
            return cVar;
        } catch (Throwable th8) {
            th = th8;
            str2 = "parse";
            pw3.p.c("parse adSocialInfo", th);
            SnsMethodCalculate.markEndTimeMs(str2, str28);
            return null;
        }
    }

    public String a() {
        SnsMethodCalculate.markStartTimeMs("getAttractPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
        p pVar = this.f447926m;
        if (pVar == null || pVar.a() == null) {
            b bVar = this.attractingAnimationInfo;
            if (bVar == null) {
                SnsMethodCalculate.markEndTimeMs("getAttractPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
                return null;
            }
            String str = bVar.pagUrl;
            SnsMethodCalculate.markEndTimeMs("getAttractPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            return str;
        }
        e eVarA = this.f447926m.a();
        eVarA.getClass();
        SnsMethodCalculate.markStartTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
        String str2 = (String) ((p0) eVarA.f447936a).a(eVarA, e.f447935d[0]);
        SnsMethodCalculate.markEndTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
        SnsMethodCalculate.markEndTimeMs("getAttractPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
        return str2;
    }

    public String b() {
        SnsMethodCalculate.markStartTimeMs("getLikeIconPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
        p pVar = this.f447926m;
        if (pVar != null && pVar.c() != null) {
            r rVarC = this.f447926m.c();
            rVarC.getClass();
            SnsMethodCalculate.markStartTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            String str = (String) ((p0) rVarC.f448002a).a(rVarC, r.f448001e[0]);
            SnsMethodCalculate.markEndTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            SnsMethodCalculate.markEndTimeMs("getLikeIconPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            return str;
        }
        if (this.attractingAnimationInfo == null) {
            SnsMethodCalculate.markEndTimeMs("getLikeIconPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            return null;
        }
        if (oj.C()) {
            String str2 = this.attractingAnimationInfo.iconPagDarkUrl;
            SnsMethodCalculate.markEndTimeMs("getLikeIconPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
            return str2;
        }
        String str3 = this.attractingAnimationInfo.iconPagUrl;
        SnsMethodCalculate.markEndTimeMs("getLikeIconPag", "com.tencent.mm.plugin.sns.storage.adsocial.AdSocialInfo");
        return str3;
    }
}
