package zx3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.c1;
import com.tencent.mm.plugin.sns.storage.n0;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.storage.p0;
import com.tencent.mm.plugin.sns.storage.t0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a */
    public m f447981a;

    /* renamed from: b */
    public m f447982b;

    /* renamed from: c */
    public final c1 f447983c;

    /* renamed from: d */
    public final c1 f447984d;

    /* renamed from: e */
    public final c1 f447985e;

    /* renamed from: f */
    public final c1 f447986f;

    /* renamed from: g */
    public r f447987g;

    /* renamed from: h */
    public int f447988h;

    /* renamed from: i */
    public e f447989i;

    /* renamed from: j */
    public int f447990j;

    /* renamed from: k */
    public int f447991k;

    /* renamed from: l */
    public String f447992l;

    /* renamed from: m */
    public v f447993m;

    /* renamed from: n */
    public a0 f447994n;

    /* renamed from: o */
    public float f447995o;

    /* renamed from: p */
    public g0 f447996p;

    /* renamed from: q */
    public String f447997q;

    /* renamed from: r */
    public t f447998r;

    /* renamed from: s */
    public y f447999s;

    /* renamed from: u */
    public static final /* synthetic */ ki5.v[] f447980u = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(p.class, "fireworkNormalIcon", "getFireworkNormalIcon()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(p.class, "fireworkNormalIconDark", "getFireworkNormalIconDark()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(p.class, "fireworkLikedIcon", "getFireworkLikedIcon()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(p.class, "fireworkLikedIconDark", "getFireworkLikedIconDark()Ljava/lang/String;", 0))};

    /* renamed from: t */
    public static final o f447979t = new o(null);

    public p() {
        int i16 = t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f447983c = new n0();
        this.f447984d = new n0();
        this.f447985e = new n0();
        this.f447986f = new n0();
    }

    public static final boolean l(SnsInfo snsInfo) {
        ADXml adXml;
        c cVar;
        SnsMethodCalculate.markStartTimeMs("isAdFireworkCheerComponentExist", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        f447979t.getClass();
        SnsMethodCalculate.markStartTimeMs("isAdFireworkCheerComponentExist", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo$Companion");
        boolean z16 = ((snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (cVar = adXml.adSocialInfo) == null) ? null : cVar.f447926m) != null;
        SnsMethodCalculate.markEndTimeMs("isAdFireworkCheerComponentExist", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo$Companion");
        SnsMethodCalculate.markEndTimeMs("isAdFireworkCheerComponentExist", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return z16;
    }

    public static final p m(Map map, String str) {
        String str2;
        r rVar;
        String str3;
        p pVar;
        String str4;
        String str5;
        Integer numG;
        Integer numG2;
        e eVar;
        p pVar2;
        String str6;
        Integer numG3;
        Integer numG4;
        v vVar;
        p pVar3;
        String str7;
        Integer numG5;
        Integer numG6;
        a0 a0Var;
        p pVar4;
        String str8;
        Integer numG7;
        Integer numG8;
        p pVar5;
        i0 i0Var;
        String str9;
        String str10;
        String str11;
        g0 g0Var;
        Integer numG9;
        Integer numG10;
        g0 g0Var2;
        t tVar;
        y yVar;
        p pVar6;
        Float fE;
        Integer numG11;
        Integer numG12;
        Integer numG13;
        String str12 = "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo";
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        f447979t.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo$Companion");
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo$Companion");
            pVar6 = null;
            SnsMethodCalculate.markEndTimeMs("parse", str12);
            return pVar6;
        }
        p pVar7 = new p();
        l lVar = m.f447973c;
        m mVarA = lVar.a(map, str.concat(".likedColor"));
        SnsMethodCalculate.markStartTimeMs("setLikedColor", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        pVar7.f447981a = mVarA;
        SnsMethodCalculate.markEndTimeMs("setLikedColor", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        m mVarA2 = lVar.a(map, str.concat(".likeButtonBgColor"));
        SnsMethodCalculate.markStartTimeMs("setLikeButtonBgColor", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        pVar7.f447982b = mVarA2;
        SnsMethodCalculate.markEndTimeMs("setLikeButtonBgColor", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        lVar.a(map, str.concat(".likeButtonBgHighlightedColor"));
        SnsMethodCalculate.markStartTimeMs("setLikeButtonBgHighlightedColor", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        SnsMethodCalculate.markEndTimeMs("setLikeButtonBgHighlightedColor", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str13 = (String) map.get(str.concat(".fireworkNormalIcon"));
        if (str13 == null) {
            str13 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setFireworkNormalIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        c1 c1Var = pVar7.f447983c;
        ki5.v[] vVarArr = f447980u;
        ((n0) c1Var).b(pVar7, vVarArr[0], str13);
        SnsMethodCalculate.markEndTimeMs("setFireworkNormalIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str14 = (String) map.get(str.concat(".fireworkNormalIconDark"));
        if (str14 == null) {
            str14 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setFireworkNormalIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        ((n0) pVar7.f447984d).b(pVar7, vVarArr[1], str14);
        SnsMethodCalculate.markEndTimeMs("setFireworkNormalIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str15 = (String) map.get(str.concat(".fireworkLikedIcon"));
        if (str15 == null) {
            str15 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setFireworkLikedIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        ((n0) pVar7.f447985e).b(pVar7, vVarArr[2], str15);
        SnsMethodCalculate.markEndTimeMs("setFireworkLikedIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str16 = (String) map.get(str.concat(".fireworkLikedIconDark"));
        if (str16 == null) {
            str16 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setFireworkLikedIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        ((n0) pVar7.f447986f).b(pVar7, vVarArr[3], str16);
        SnsMethodCalculate.markEndTimeMs("setFireworkLikedIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        q qVar = r.f448000d;
        String strConcat = str.concat(".fireworkIconPag");
        qVar.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag$Companion");
        if (strConcat == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag$Companion");
            str4 = "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo";
            str2 = "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo$Companion";
            pVar = pVar7;
            str3 = ".pagUrl";
            str5 = "setHeight";
            rVar = null;
        } else {
            str2 = "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo$Companion";
            rVar = new r();
            String str17 = (String) map.get(strConcat.concat(".pagUrl"));
            str3 = ".pagUrl";
            if (str17 == null) {
                str17 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            pVar = pVar7;
            c1 c1Var2 = rVar.f448002a;
            ki5.v[] vVarArr2 = r.f448001e;
            str4 = "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo";
            ((p0) c1Var2).b(rVar, vVarArr2[0], str17);
            SnsMethodCalculate.markEndTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            String str18 = (String) map.get(strConcat.concat(".pagMD5"));
            if (str18 == null) {
                str18 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            rVar.f448003b = str18;
            SnsMethodCalculate.markEndTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            String str19 = (String) map.get(strConcat.concat(".width"));
            if (str19 != null && (numG2 = wk5.h0.g(str19)) != null) {
                numG2.intValue();
            }
            SnsMethodCalculate.markStartTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            SnsMethodCalculate.markEndTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            String str20 = (String) map.get(strConcat.concat(".height"));
            if (str20 != null && (numG = wk5.h0.g(str20)) != null) {
                numG.intValue();
            }
            SnsMethodCalculate.markStartTimeMs("setHeight", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            SnsMethodCalculate.markEndTimeMs("setHeight", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            String str21 = (String) map.get(strConcat.concat(".pagThumbUrl"));
            if (str21 == null) {
                str21 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            str5 = "setHeight";
            ((n0) rVar.f448004c).b(rVar, vVarArr2[1], str21);
            SnsMethodCalculate.markEndTimeMs("setPagThumbUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkIconPag$Companion");
        }
        if (rVar == null) {
            rVar = null;
        }
        String str22 = str4;
        SnsMethodCalculate.markStartTimeMs("setFireworkIconPag", str22);
        p pVar8 = pVar;
        pVar8.f447987g = rVar;
        SnsMethodCalculate.markEndTimeMs("setFireworkIconPag", str22);
        String str23 = (String) map.get(str.concat(".attractDelayTime"));
        int iIntValue = (str23 == null || (numG13 = wk5.h0.g(str23)) == null) ? 0 : numG13.intValue();
        SnsMethodCalculate.markStartTimeMs("setAttractDelayTime", str22);
        pVar8.f447988h = iIntValue;
        SnsMethodCalculate.markEndTimeMs("setAttractDelayTime", str22);
        d dVar = e.f447934c;
        String strConcat2 = str.concat(".attractPag");
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag$Companion");
        if (strConcat2 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag$Companion");
            pVar2 = pVar8;
            str6 = str5;
            eVar = null;
        } else {
            eVar = new e();
            String str24 = (String) map.get(strConcat2.concat(str3));
            if (str24 == null) {
                str24 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            pVar2 = pVar8;
            ((p0) eVar.f447936a).b(eVar, e.f447935d[0], str24);
            SnsMethodCalculate.markEndTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            String str25 = (String) map.get(strConcat2.concat(".pagMD5"));
            if (str25 == null) {
                str25 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            eVar.f447937b = str25;
            SnsMethodCalculate.markEndTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            String str26 = (String) map.get(strConcat2.concat(".width"));
            if (str26 != null && (numG4 = wk5.h0.g(str26)) != null) {
                numG4.intValue();
            }
            SnsMethodCalculate.markStartTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            SnsMethodCalculate.markEndTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            String str27 = (String) map.get(strConcat2.concat(".height"));
            if (str27 != null && (numG3 = wk5.h0.g(str27)) != null) {
                numG3.intValue();
            }
            str6 = str5;
            SnsMethodCalculate.markStartTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.AttractPag$Companion");
        }
        if (eVar == null) {
            eVar = null;
        }
        SnsMethodCalculate.markStartTimeMs("setAttractPag", str22);
        p pVar9 = pVar2;
        pVar9.f447989i = eVar;
        SnsMethodCalculate.markEndTimeMs("setAttractPag", str22);
        String str28 = (String) map.get(str.concat(".vibrateDelayTime"));
        int iIntValue2 = (str28 == null || (numG12 = wk5.h0.g(str28)) == null) ? 0 : numG12.intValue();
        SnsMethodCalculate.markStartTimeMs("setVibrateDelayTime", str22);
        pVar9.f447990j = iIntValue2;
        SnsMethodCalculate.markEndTimeMs("setVibrateDelayTime", str22);
        String str29 = (String) map.get(str.concat(".refreshTime"));
        int iIntValue3 = (str29 == null || (numG11 = wk5.h0.g(str29)) == null) ? 0 : numG11.intValue();
        SnsMethodCalculate.markStartTimeMs("setRefreshTime", str22);
        pVar9.f447991k = iIntValue3;
        SnsMethodCalculate.markEndTimeMs("setRefreshTime", str22);
        String str30 = (String) map.get(str.concat(".commentDescHint"));
        if (str30 == null) {
            str30 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setCommentDescHint", str22);
        pVar9.f447992l = str30;
        SnsMethodCalculate.markEndTimeMs("setCommentDescHint", str22);
        u uVar = v.f448014c;
        String strConcat3 = str.concat(".fullScreenPag");
        uVar.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag$Companion");
        if (strConcat3 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag$Companion");
            str7 = str22;
            pVar3 = pVar9;
            vVar = null;
        } else {
            vVar = new v();
            String str31 = (String) map.get(strConcat3.concat(str3));
            if (str31 == null) {
                str31 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            pVar3 = pVar9;
            str7 = str22;
            ((p0) vVar.f448016a).b(vVar, v.f448015d[0], str31);
            SnsMethodCalculate.markEndTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            String str32 = (String) map.get(strConcat3.concat(".pagMD5"));
            if (str32 == null) {
                str32 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            vVar.f448017b = str32;
            SnsMethodCalculate.markEndTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            String str33 = (String) map.get(strConcat3.concat(".width"));
            if (str33 != null && (numG6 = wk5.h0.g(str33)) != null) {
                numG6.intValue();
            }
            SnsMethodCalculate.markStartTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            SnsMethodCalculate.markEndTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            String str34 = (String) map.get(strConcat3.concat(".height"));
            if (str34 != null && (numG5 = wk5.h0.g(str34)) != null) {
                numG5.intValue();
            }
            SnsMethodCalculate.markStartTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FullScreenPag$Companion");
        }
        if (vVar == null) {
            vVar = null;
        }
        String str35 = str7;
        SnsMethodCalculate.markStartTimeMs("setFullScreenPag", str35);
        p pVar10 = pVar3;
        pVar10.f447993m = vVar;
        SnsMethodCalculate.markEndTimeMs("setFullScreenPag", str35);
        z zVar = a0.f447904c;
        String strConcat4 = str.concat(".lowQualityFullScreenPag");
        zVar.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag$Companion");
        if (strConcat4 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag$Companion");
            str8 = str35;
            pVar4 = pVar10;
            a0Var = null;
        } else {
            a0Var = new a0();
            String str36 = (String) map.get(strConcat4.concat(str3));
            if (str36 == null) {
                str36 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            pVar4 = pVar10;
            str8 = str35;
            ((p0) a0Var.f447906a).b(a0Var, a0.f447905d[0], str36);
            SnsMethodCalculate.markEndTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            String str37 = (String) map.get(strConcat4.concat(".pagMD5"));
            if (str37 == null) {
                str37 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            a0Var.f447907b = str37;
            SnsMethodCalculate.markEndTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            String str38 = (String) map.get(strConcat4.concat(".width"));
            if (str38 != null && (numG8 = wk5.h0.g(str38)) != null) {
                numG8.intValue();
            }
            SnsMethodCalculate.markStartTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            SnsMethodCalculate.markEndTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            String str39 = (String) map.get(strConcat4.concat(".height"));
            if (str39 != null && (numG7 = wk5.h0.g(str39)) != null) {
                numG7.intValue();
            }
            SnsMethodCalculate.markStartTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.LowQualityFullScreenPag$Companion");
        }
        if (a0Var == null) {
            a0Var = null;
        }
        String str40 = str8;
        SnsMethodCalculate.markStartTimeMs("setLowQualityFullScreenPag", str40);
        p pVar11 = pVar4;
        pVar11.f447994n = a0Var;
        SnsMethodCalculate.markEndTimeMs("setLowQualityFullScreenPag", str40);
        String str41 = (String) map.get(str.concat(".fullScreenCanCloseDelayTime"));
        float fFloatValue = (str41 == null || (fE = wk5.g0.e(str41)) == null) ? 0.0f : fE.floatValue();
        SnsMethodCalculate.markStartTimeMs("setFullScreenCanCloseDelayTime", str40);
        pVar11.f447995o = fFloatValue;
        SnsMethodCalculate.markEndTimeMs("setFullScreenCanCloseDelayTime", str40);
        f0 f0Var = g0.f447953d;
        String strConcat5 = str.concat(".topLikeAreaInfo");
        f0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo$Companion");
        if (strConcat5 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo$Companion");
            str9 = str40;
            pVar5 = pVar11;
            g0Var2 = null;
        } else {
            g0 g0Var3 = new g0();
            h0 h0Var = i0.f447967c;
            String strConcat6 = strConcat5.concat(".topLikePag");
            h0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag$Companion");
            if (strConcat6 == null) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag$Companion");
                str10 = "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo$Companion";
                str9 = str40;
                pVar5 = pVar11;
                str11 = strConcat5;
                g0Var = g0Var3;
                i0Var = null;
            } else {
                pVar5 = pVar11;
                i0Var = new i0();
                str9 = str40;
                String str42 = (String) map.get(strConcat6.concat(str3));
                str10 = "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo$Companion";
                if (str42 == null) {
                    str42 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                str11 = strConcat5;
                g0Var = g0Var3;
                ((p0) i0Var.f447969a).b(i0Var, i0.f447968d[0], str42);
                SnsMethodCalculate.markEndTimeMs("setPagUrl", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                String str43 = (String) map.get(strConcat6.concat(".pagMD5"));
                if (str43 == null) {
                    str43 = "";
                }
                SnsMethodCalculate.markStartTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                i0Var.f447970b = str43;
                SnsMethodCalculate.markEndTimeMs("setPagMD5", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                String str44 = (String) map.get(strConcat6.concat(".width"));
                if (str44 != null && (numG10 = wk5.h0.g(str44)) != null) {
                    numG10.intValue();
                }
                SnsMethodCalculate.markStartTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                SnsMethodCalculate.markEndTimeMs("setWidth", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                String str45 = (String) map.get(strConcat6.concat(".height"));
                if (str45 != null && (numG9 = wk5.h0.g(str45)) != null) {
                    numG9.intValue();
                }
                SnsMethodCalculate.markStartTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                SnsMethodCalculate.markEndTimeMs(str6, "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag");
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikePag$Companion");
            }
            if (i0Var == null) {
                i0Var = null;
            }
            SnsMethodCalculate.markStartTimeMs("setTopLikePag", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
            g0 g0Var4 = g0Var;
            g0Var4.f447955a = i0Var;
            SnsMethodCalculate.markEndTimeMs("setTopLikePag", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
            String str46 = str11;
            String str47 = (String) map.get(str46.concat(".topLikeTitle"));
            if (str47 == null) {
                str47 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setTopLikeTitle", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
            g0Var4.f447956b = str47;
            SnsMethodCalculate.markEndTimeMs("setTopLikeTitle", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
            String str48 = (String) map.get(str46.concat(".topLikeBackgroundImage"));
            if (str48 == null) {
                str48 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setTopLikeBackgroundImage", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
            ((n0) g0Var4.f447957c).b(g0Var4, g0.f447954e[0], str48);
            SnsMethodCalculate.markEndTimeMs("setTopLikeBackgroundImage", "com.tencent.mm.plugin.sns.storage.adsocial.TopLikeAreaInfo");
            SnsMethodCalculate.markEndTimeMs("parse", str10);
            g0Var2 = g0Var4;
        }
        if (g0Var2 == null) {
            g0Var2 = null;
        }
        str12 = str9;
        SnsMethodCalculate.markStartTimeMs("setTopLikeAreaInfo", str12);
        p pVar12 = pVar5;
        pVar12.f447996p = g0Var2;
        SnsMethodCalculate.markEndTimeMs("setTopLikeAreaInfo", str12);
        String str49 = (String) map.get(str.concat(".bottomButtonTitle"));
        if (str49 == null) {
            str49 = "";
        }
        SnsMethodCalculate.markStartTimeMs("setBottomButtonTitle", str12);
        pVar12.f447997q = str49;
        SnsMethodCalculate.markEndTimeMs("setBottomButtonTitle", str12);
        s sVar = t.f448005h;
        String strConcat7 = str.concat(".tagInfo");
        sVar.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo$Companion");
        if (strConcat7 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo$Companion");
            tVar = null;
        } else {
            tVar = new t();
            String str50 = (String) map.get(strConcat7.concat(".numberRequestId"));
            if (str50 == null) {
                str50 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            tVar.f448007a = str50;
            SnsMethodCalculate.markEndTimeMs("setNumberRequestId", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            String str51 = (String) map.get(strConcat7.concat(".numberDefaultTitle"));
            if (str51 == null) {
                str51 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            tVar.f448008b = str51;
            SnsMethodCalculate.markEndTimeMs("setNumberDefaultTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            String str52 = (String) map.get(strConcat7.concat(".numberDesc"));
            if (str52 == null) {
                str52 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setNumberDesc", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            tVar.f448009c = str52;
            SnsMethodCalculate.markEndTimeMs("setNumberDesc", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            String str53 = (String) map.get(strConcat7.concat(".jumpLinkTitle"));
            if (str53 == null) {
                str53 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setJumpLinkTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            tVar.f448010d = str53;
            SnsMethodCalculate.markEndTimeMs("setJumpLinkTitle", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            String str54 = (String) map.get(strConcat7.concat(".jumpLinkIconLight"));
            if (str54 == null) {
                str54 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setJumpLinkIconLight", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            c1 c1Var3 = tVar.f448011e;
            ki5.v[] vVarArr3 = t.f448006i;
            ((n0) c1Var3).b(tVar, vVarArr3[0], str54);
            SnsMethodCalculate.markEndTimeMs("setJumpLinkIconLight", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            String str55 = (String) map.get(strConcat7.concat(".jumpLinkIconDark"));
            if (str55 == null) {
                str55 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setJumpLinkIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            ((n0) tVar.f448012f).b(tVar, vVarArr3[1], str55);
            SnsMethodCalculate.markEndTimeMs("setJumpLinkIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            AdClickActionInfo adClickActionInfoF = AdClickActionInfo.f(map, strConcat7.concat(".jumpLinkActionInfo"));
            SnsMethodCalculate.markStartTimeMs("setJumpLinkActionInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            ((com.tencent.mm.plugin.sns.storage.h0) tVar.f448013g).b(tVar, vVarArr3[2], adClickActionInfoF);
            SnsMethodCalculate.markEndTimeMs("setJumpLinkActionInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkTagInfo$Companion");
        }
        if (tVar == null) {
            tVar = null;
        }
        SnsMethodCalculate.markStartTimeMs("setTagInfo", str12);
        pVar12.f447998r = tVar;
        SnsMethodCalculate.markEndTimeMs("setTagInfo", str12);
        x xVar = y.f448019f;
        String strConcat8 = str.concat(".guideHalfScreenInfo");
        xVar.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo$Companion");
        if (strConcat8 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo$Companion");
            yVar = null;
        } else {
            yVar = new y();
            String str56 = (String) map.get(strConcat8.concat(".icon"));
            if (str56 == null) {
                str56 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setIcon", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            c1 c1Var4 = yVar.f448021a;
            ki5.v[] vVarArr4 = y.f448020g;
            ((n0) c1Var4).b(yVar, vVarArr4[0], str56);
            SnsMethodCalculate.markEndTimeMs("setIcon", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            String str57 = (String) map.get(strConcat8.concat(".iconDark"));
            if (str57 == null) {
                str57 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            ((n0) yVar.f448022b).b(yVar, vVarArr4[1], str57);
            SnsMethodCalculate.markEndTimeMs("setIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            String str58 = (String) map.get(strConcat8.concat(".title"));
            if (str58 == null) {
                str58 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setTitle", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            yVar.f448023c = str58;
            SnsMethodCalculate.markEndTimeMs("setTitle", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            String str59 = (String) map.get(strConcat8.concat(".desc"));
            if (str59 == null) {
                str59 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setDesc", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            yVar.f448024d = str59;
            SnsMethodCalculate.markEndTimeMs("setDesc", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            String str60 = (String) map.get(strConcat8.concat(".buttonTitle"));
            String str61 = str60 == null ? "" : str60;
            SnsMethodCalculate.markStartTimeMs("setButtonTitle", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            yVar.f448025e = str61;
            SnsMethodCalculate.markEndTimeMs("setButtonTitle", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo");
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.adsocial.GuideHalfScreenInfo$Companion");
        }
        y yVar2 = yVar == null ? null : yVar;
        SnsMethodCalculate.markStartTimeMs("setGuideHalfScreenInfo", str12);
        pVar12.f447999s = yVar2;
        SnsMethodCalculate.markEndTimeMs("setGuideHalfScreenInfo", str12);
        SnsMethodCalculate.markEndTimeMs("parse", str2);
        pVar6 = pVar12;
        SnsMethodCalculate.markEndTimeMs("parse", str12);
        return pVar6;
    }

    public final e a() {
        SnsMethodCalculate.markStartTimeMs("getAttractPag", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        e eVar = this.f447989i;
        SnsMethodCalculate.markEndTimeMs("getAttractPag", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return eVar;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getCommentDescHint", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str = this.f447992l;
        SnsMethodCalculate.markEndTimeMs("getCommentDescHint", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return str;
    }

    public final r c() {
        SnsMethodCalculate.markStartTimeMs("getFireworkIconPag", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        r rVar = this.f447987g;
        SnsMethodCalculate.markEndTimeMs("getFireworkIconPag", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return rVar;
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("getFireworkLikedIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str = (String) ((n0) this.f447985e).a(this, f447980u[2]);
        SnsMethodCalculate.markEndTimeMs("getFireworkLikedIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return str;
    }

    public final String e() {
        SnsMethodCalculate.markStartTimeMs("getFireworkLikedIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str = (String) ((n0) this.f447986f).a(this, f447980u[3]);
        SnsMethodCalculate.markEndTimeMs("getFireworkLikedIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return str;
    }

    public final String f() {
        SnsMethodCalculate.markStartTimeMs("getFireworkNormalIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str = (String) ((n0) this.f447983c).a(this, f447980u[0]);
        SnsMethodCalculate.markEndTimeMs("getFireworkNormalIcon", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return str;
    }

    public final String g() {
        SnsMethodCalculate.markStartTimeMs("getFireworkNormalIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        String str = (String) ((n0) this.f447984d).a(this, f447980u[1]);
        SnsMethodCalculate.markEndTimeMs("getFireworkNormalIconDark", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return str;
    }

    public final v h() {
        SnsMethodCalculate.markStartTimeMs("getFullScreenPag", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        v vVar = this.f447993m;
        SnsMethodCalculate.markEndTimeMs("getFullScreenPag", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return vVar;
    }

    public final y i() {
        SnsMethodCalculate.markStartTimeMs("getGuideHalfScreenInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        y yVar = this.f447999s;
        SnsMethodCalculate.markEndTimeMs("getGuideHalfScreenInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return yVar;
    }

    public final t j() {
        SnsMethodCalculate.markStartTimeMs("getTagInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        t tVar = this.f447998r;
        SnsMethodCalculate.markEndTimeMs("getTagInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return tVar;
    }

    public final g0 k() {
        SnsMethodCalculate.markStartTimeMs("getTopLikeAreaInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        g0 g0Var = this.f447996p;
        SnsMethodCalculate.markEndTimeMs("getTopLikeAreaInfo", "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo");
        return g0Var;
    }
}
