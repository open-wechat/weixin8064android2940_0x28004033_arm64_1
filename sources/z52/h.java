package z52;

import ah0.b0;
import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import gl.i4;
import ht4.e0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.g0;
import ph5.p0;
import qb2.nc;
import wq4.a40;
import wq4.a70;
import wq4.b70;
import wq4.c70;
import wq4.d70;
import wq4.jo1;
import wq4.oo1;
import wq4.po1;
import wq4.r56;
import wq4.s56;
import wq4.sf4;

/* loaded from: classes3.dex */
public final class h extends i4 {
    public static final f J1 = new f(null);
    public static final e0 K1 = i4.initAutoDBInfo(i4.class);

    /* JADX WARN: Removed duplicated region for block: B:169:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map D0() {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z52.h.D0():java.util.Map");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0037, code lost:
    
        if (r0 == null) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String E0() {
        /*
            r7 = this;
            qb2.nc r0 = qb2.nc.f334681a
            boolean r0 = qb2.nc.f334703o
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L69
            boolean r0 = r7.W0()
            if (r0 == 0) goto L69
            java.lang.String r0 = r7.F0()
            wq4.c70 r0 = r7.K0(r0)
            r4 = 5
            java.lang.String r5 = ""
            if (r0 == 0) goto L53
            r6 = 3
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r6)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.getString(r3)
            if (r0 == 0) goto L3d
            int r6 = r0.length()
            if (r6 <= 0) goto L32
            goto L33
        L32:
            r2 = r3
        L33:
            if (r2 == 0) goto L36
            goto L37
        L36:
            r0 = r1
        L37:
            if (r0 != 0) goto L3a
            goto L3d
        L3a:
            r5 = r0
            goto Lc5
        L3d:
            wq4.b70 r0 = r7.J0()
            if (r0 == 0) goto L4f
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r4)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto L4f
            java.lang.String r1 = r0.getString(r3)
        L4f:
            if (r1 != 0) goto Lc4
            goto Lc5
        L53:
            wq4.b70 r0 = r7.J0()
            if (r0 == 0) goto Lc5
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r4)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto Lc5
            java.lang.String r0 = r0.getString(r3)
            if (r0 != 0) goto L3a
            goto Lc5
        L69:
            wq4.s56 r0 = r7.S0()
            if (r0 == 0) goto La4
            r4 = 16
            com.tencent.mm.protobuf.f r4 = r0.getCustom(r4)
            wq4.wf5 r4 = (wq4.wf5) r4
            if (r4 == 0) goto La4
            java.lang.String r4 = r4.getString(r3)
            if (r4 == 0) goto La4
            wq4.r56 r5 = r7.field_switchSkinInfo
            if (r5 == 0) goto L8c
            r6 = 4
            boolean r5 = r5.getBoolean(r6)
            if (r5 != r2) goto L8c
            r5 = r2
            goto L8d
        L8c:
            r5 = r3
        L8d:
            if (r5 == 0) goto L9c
            int r5 = r4.length()
            if (r5 <= 0) goto L97
            r5 = r2
            goto L98
        L97:
            r5 = r3
        L98:
            if (r5 == 0) goto L9c
            r5 = r2
            goto L9d
        L9c:
            r5 = r3
        L9d:
            if (r5 == 0) goto La1
            r5 = r4
            goto La2
        La1:
            r5 = r1
        La2:
            if (r5 != 0) goto Lc5
        La4:
            if (r0 == 0) goto Lbf
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.getString(r3)
            if (r0 == 0) goto Lbf
            int r4 = r0.length()
            if (r4 <= 0) goto Lbb
            goto Lbc
        Lbb:
            r2 = r3
        Lbc:
            if (r2 == 0) goto Lbf
            r1 = r0
        Lbf:
            if (r1 != 0) goto Lc4
            java.lang.String r5 = r7.field_animationPagUrl
            goto Lc5
        Lc4:
            r5 = r1
        Lc5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: z52.h.E0():java.lang.String");
    }

    public final String F0() {
        LinkedList<a70> linkedList;
        StringBuilder sb6;
        String string;
        b70 b70VarJ0 = J0();
        if (b70VarJ0 != null) {
            linkedList = new LinkedList(b70VarJ0.getList(0));
            g0.t(linkedList, g.f441978d);
        } else {
            linkedList = null;
        }
        if (linkedList != null) {
            sb6 = null;
            for (a70 a70Var : linkedList) {
                if (sb6 == null) {
                    b70 b70VarJ02 = J0();
                    if (b70VarJ02 == null || (string = b70VarJ02.getString(7)) == null) {
                        string = "";
                    }
                    sb6 = new StringBuilder(string);
                }
                sb6.append("_" + a70Var.getString(2));
            }
        } else {
            sb6 = null;
        }
        String string2 = sb6 != null ? sb6.toString() : null;
        return string2 == null ? "" : string2;
    }

    public final LinkedList G0() {
        oo1 oo1Var = this.field_batchConfigLive;
        LinkedList list = oo1Var != null ? oo1Var.getList(0) : null;
        return list == null ? new LinkedList() : list;
    }

    public final String I0() {
        String string;
        d70 d70Var;
        b70 b70VarJ0 = J0();
        if (b70VarJ0 == null || (d70Var = (d70) b70VarJ0.getCustom(1)) == null) {
            string = null;
        } else if (!d70Var.getBoolean(0) || !d70Var.getBoolean(4) || (string = d70Var.getString(3)) == null) {
            string = "";
        }
        return string == null ? "" : string;
    }

    public final b70 J0() {
        if (W0()) {
            return this.field_customGiftInfo;
        }
        return null;
    }

    public final c70 K0(String resourceKey) {
        b70 b70VarJ0;
        LinkedList list;
        o.g(resourceKey, "resourceKey");
        Object obj = null;
        m2.j("FinderLiveGiftInfo", "getCustomGiftResource resourceKey:".concat(resourceKey), null);
        if ((resourceKey.length() == 0) || (b70VarJ0 = J0()) == null || (list = b70VarJ0.getList(2)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (o.b(((c70) next).getString(0), resourceKey)) {
                obj = next;
                break;
            }
        }
        return (c70) obj;
    }

    public final String L0() {
        b70 b70VarJ0 = J0();
        if (b70VarJ0 == null) {
            return "";
        }
        d70 d70Var = (d70) b70VarJ0.getCustom(1);
        if (d70Var == null || !d70Var.getBoolean(0) || !d70Var.getBoolean(4)) {
            return "";
        }
        String string = d70Var.getString(5);
        if (string != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        String string2 = d70Var.getString(3);
        return string2 == null ? "" : string2;
    }

    public final String O0() {
        po1 po1Var = new po1();
        byte[] bArr = this.field_customInfo;
        if (bArr == null) {
            po1Var = null;
        } else {
            try {
                po1Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        String string = po1Var != null ? po1Var.getString(2) : null;
        return string == null ? "" : string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0037, code lost:
    
        if (r0 == null) goto L104;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String P0() {
        /*
            r7 = this;
            qb2.nc r0 = qb2.nc.f334681a
            boolean r0 = qb2.nc.f334703o
            r1 = 4
            r2 = 0
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L69
            boolean r0 = r7.W0()
            if (r0 == 0) goto L69
            java.lang.String r0 = r7.F0()
            wq4.c70 r0 = r7.K0(r0)
            r5 = 6
            java.lang.String r6 = ""
            if (r0 == 0) goto L53
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.getString(r4)
            if (r0 == 0) goto L3d
            int r1 = r0.length()
            if (r1 <= 0) goto L32
            goto L33
        L32:
            r3 = r4
        L33:
            if (r3 == 0) goto L36
            goto L37
        L36:
            r0 = r2
        L37:
            if (r0 != 0) goto L3a
            goto L3d
        L3a:
            r6 = r0
            goto Lc5
        L3d:
            wq4.b70 r0 = r7.J0()
            if (r0 == 0) goto L4f
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r5)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto L4f
            java.lang.String r2 = r0.getString(r4)
        L4f:
            if (r2 != 0) goto Lc4
            goto Lc5
        L53:
            wq4.b70 r0 = r7.J0()
            if (r0 == 0) goto Lc5
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r5)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto Lc5
            java.lang.String r0 = r0.getString(r4)
            if (r0 != 0) goto L3a
            goto Lc5
        L69:
            wq4.s56 r0 = r7.S0()
            if (r0 == 0) goto La3
            r5 = 17
            com.tencent.mm.protobuf.f r5 = r0.getCustom(r5)
            wq4.wf5 r5 = (wq4.wf5) r5
            if (r5 == 0) goto La3
            java.lang.String r5 = r5.getString(r4)
            if (r5 == 0) goto La3
            wq4.r56 r6 = r7.field_switchSkinInfo
            if (r6 == 0) goto L8b
            boolean r1 = r6.getBoolean(r1)
            if (r1 != r3) goto L8b
            r1 = r3
            goto L8c
        L8b:
            r1 = r4
        L8c:
            if (r1 == 0) goto L9b
            int r1 = r5.length()
            if (r1 <= 0) goto L96
            r1 = r3
            goto L97
        L96:
            r1 = r4
        L97:
            if (r1 == 0) goto L9b
            r1 = r3
            goto L9c
        L9b:
            r1 = r4
        L9c:
            if (r1 == 0) goto La0
            r6 = r5
            goto La1
        La0:
            r6 = r2
        La1:
            if (r6 != 0) goto Lc5
        La3:
            if (r0 == 0) goto Lbf
            r1 = 2
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            wq4.wf5 r0 = (wq4.wf5) r0
            if (r0 == 0) goto Lbf
            java.lang.String r0 = r0.getString(r4)
            if (r0 == 0) goto Lbf
            int r1 = r0.length()
            if (r1 <= 0) goto Lbb
            goto Lbc
        Lbb:
            r3 = r4
        Lbc:
            if (r3 == 0) goto Lbf
            r2 = r0
        Lbf:
            if (r2 != 0) goto Lc4
            java.lang.String r6 = r7.field_landscapePagUrl
            goto Lc5
        Lc4:
            r6 = r2
        Lc5:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z52.h.P0():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0068, code lost:
    
        if (r0 == null) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x009a, code lost:
    
        if (r0 == null) goto L184;
     */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String Q0() {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z52.h.Q0():java.lang.String");
    }

    public final float R0() {
        nc ncVar = nc.f334681a;
        if (nc.f334703o && W0()) {
            b70 b70VarJ0 = J0();
            if (b70VarJ0 != null) {
                return J1.a("", b70VarJ0.getList(0), (d70) b70VarJ0.getCustom(1)) + this.field_price;
            }
            m2.s("FinderLiveGiftInfo", "getCustomGiftPrice but customGiftInfo is null!", null);
            return this.field_price;
        }
        s56 s56VarS0 = S0();
        if (s56VarS0 != null) {
            Float fValueOf = Float.valueOf(s56VarS0.getFloat(5));
            float fFloatValue = fValueOf.floatValue();
            r56 r56Var = this.field_switchSkinInfo;
            Float f16 = (r56Var != null && r56Var.getBoolean(4)) && fFloatValue > this.field_price ? fValueOf : null;
            if (f16 != null) {
                return f16.floatValue();
            }
        }
        return this.field_price;
    }

    public final s56 S0() {
        r56 r56Var;
        Object obj = null;
        if (!d1() || (r56Var = this.field_switchSkinInfo) == null) {
            return null;
        }
        String string = r56Var.getString(2);
        if (string == null) {
            string = r56Var.getString(1);
        }
        LinkedList list = r56Var.getList(0);
        o.f(list, "getSwitch_skin_info_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (o.b(((s56) next).getString(0), string)) {
                obj = next;
                break;
            }
        }
        return (s56) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x0067, code lost:
    
        if (r0 == null) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0099, code lost:
    
        if (r0 == null) goto L182;
     */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:239:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String V0() {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z52.h.V0():java.lang.String");
    }

    public final boolean W0() {
        return v.y(this.field_flag, 2048);
    }

    public final boolean Y0() {
        return v.y(this.field_flag, 1);
    }

    public final boolean Z0() {
        return v.y(this.field_flag, 4096);
    }

    public final boolean c1() {
        return v.y(this.field_flag, 512);
    }

    public final boolean d1() {
        return v.y(this.field_flag, 1024);
    }

    public final jo1 e1() {
        jo1 jo1Var = new jo1();
        jo1Var.set(0, this.field_rewardProductId);
        jo1Var.set(1, Integer.valueOf(this.field_businessType));
        jo1Var.set(2, this.field_thumbnailFileUrl);
        jo1Var.set(3, this.field_previewPagUrl);
        jo1Var.set(4, this.field_animationPagUrl);
        jo1Var.set(5, this.field_thumbnailMd5);
        jo1Var.set(6, this.field_previewPagMd5);
        jo1Var.set(7, this.field_animationPagMd5);
        jo1Var.set(10, Integer.valueOf(this.field_giftType));
        jo1Var.set(8, this.field_name);
        jo1Var.set(9, Float.valueOf(this.field_price));
        jo1Var.set(12, Integer.valueOf(this.field_flag));
        jo1Var.set(11, Integer.valueOf(this.field_unlockIntimacyLevel));
        jo1Var.set(13, this.field_landscapePagUrl);
        jo1Var.set(14, this.field_landscapePagMd5);
        byte[] bArr = this.field_customInfo;
        jo1Var.set(15, bArr != null ? b0.h(bArr) : null);
        jo1Var.set(16, Integer.valueOf(this.field_globalUnlockLevel));
        jo1Var.set(17, this.field_tagColor);
        jo1Var.set(18, this.field_tagText);
        jo1Var.set(23, this.field_batchConfigLive);
        jo1Var.set(24, this.field_description);
        jo1Var.set(25, this.field_jumpInfo);
        jo1Var.set(26, Boolean.valueOf(this.field_needUnlock == 1));
        jo1Var.set(27, Boolean.valueOf(this.field_disableCombo));
        LinkedList list = jo1Var.getList(28);
        sf4 sf4Var = this.field_multiAnimationList;
        List list2 = sf4Var != null ? sf4Var.getList(0) : null;
        if (list2 == null) {
            list2 = p0.f327427d;
        }
        list.addAll(list2);
        jo1Var.set(29, this.field_switchSkinInfo);
        jo1Var.set(30, this.field_customGiftInfo);
        jo1Var.set(31, Integer.valueOf(this.field_freeGiftSeq));
        jo1Var.set(32, this.field_foregroundInfo);
        jo1Var.set(33, Boolean.valueOf(this.field_use_rfx_pag));
        return jo1Var;
    }

    @Override // gl.i4, ht4.f0
    public e0 getDBInfo() {
        e0 info = K1;
        o.f(info, "info");
        return info;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("id: ");
        sb6.append(this.field_rewardProductId);
        sb6.append(", name:");
        sb6.append(this.field_name);
        sb6.append(", giftIndex:");
        sb6.append(this.field_giftIndex);
        sb6.append(", flag:");
        sb6.append(this.field_flag);
        sb6.append(",url: ");
        sb6.append(this.field_thumbnailFileUrl);
        sb6.append(", isFansGift: ");
        sb6.append(Y0());
        sb6.append(", previewUrl:");
        sb6.append(this.field_previewPagUrl);
        sb6.append(", animationUrl:");
        sb6.append(this.field_animationPagUrl);
        sb6.append(", landUrl:");
        sb6.append(this.field_landscapePagUrl);
        sb6.append(", isSwitchSkinGift:");
        sb6.append(d1());
        sb6.append(", hasCustomText:");
        r56 r56Var = this.field_switchSkinInfo;
        sb6.append(r56Var != null ? Boolean.valueOf(r56Var.getBoolean(4)) : null);
        sb6.append(", skinColor:");
        s56 s56VarS0 = S0();
        sb6.append(s56VarS0 != null ? s56VarS0.getString(6) : null);
        sb6.append(",customGiftInfo.key:");
        b70 b70Var = this.field_customGiftInfo;
        sb6.append(b70Var != null ? b70Var.getString(7) : null);
        return sb6.toString();
    }

    public final String y0() {
        LinkedList<a70> list;
        Object next;
        b70 b70VarJ0 = J0();
        if (b70VarJ0 != null && (list = b70VarJ0.getList(0)) != null) {
            for (a70 a70Var : list) {
                boolean z16 = true;
                LinkedList list2 = a70Var.getList(1);
                o.f(list2, "getComponent_value_list(...)");
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (o.b(((a40) next).getString(0), a70Var.getString(2))) {
                        break;
                    }
                }
                a40 a40Var = (a40) next;
                if (a40Var == null || !a40Var.getBoolean(3)) {
                    z16 = false;
                }
                if (z16) {
                    return a70Var.getString(0);
                }
            }
        }
        return null;
    }
}
