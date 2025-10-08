package z8;

import android.text.SpannableStringBuilder;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import j9.o;
import j9.p;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes15.dex */
public final class g extends h {

    /* renamed from: f */
    public final p f442762f = new p();

    /* renamed from: g */
    public final o f442763g = new o();

    /* renamed from: h */
    public final int f442764h;

    /* renamed from: i */
    public final e[] f442765i;

    /* renamed from: j */
    public e f442766j;

    /* renamed from: k */
    public List f442767k;

    /* renamed from: l */
    public List f442768l;

    /* renamed from: m */
    public f f442769m;

    /* renamed from: n */
    public int f442770n;

    public g(int i16) {
        this.f442764h = i16 == -1 ? 1 : i16;
        this.f442765i = new e[8];
        for (int i17 = 0; i17 < 8; i17++) {
            this.f442765i[i17] = new e();
        }
        this.f442766j = this.f442765i[0];
        i();
    }

    @Override // z8.h
    public y8.d d() {
        List list = this.f442767k;
        this.f442768l = list;
        return new j(list);
    }

    @Override // z8.h
    public void e(y8.i iVar) {
        byte[] bArrArray = iVar.f219617f.array();
        int iLimit = iVar.f219617f.limit();
        p pVar = this.f442762f;
        pVar.u(bArrArray, iLimit);
        while (pVar.f278623c - pVar.f278622b >= 3) {
            int iM = pVar.m() & 7;
            int i16 = iM & 3;
            boolean z16 = (iM & 4) == 4;
            byte bM = (byte) pVar.m();
            byte bM2 = (byte) pVar.m();
            if (i16 == 2 || i16 == 3) {
                if (z16) {
                    if (i16 == 3) {
                        g();
                        int i17 = (bM & 192) >> 6;
                        int i18 = bM & 63;
                        if (i18 == 0) {
                            i18 = 64;
                        }
                        f fVar = new f(i17, i18);
                        this.f442769m = fVar;
                        int i19 = fVar.f442761c;
                        fVar.f442761c = i19 + 1;
                        fVar.f442760b[i19] = bM2;
                    } else {
                        j9.a.a(i16 == 2);
                        f fVar2 = this.f442769m;
                        if (fVar2 != null) {
                            byte[] bArr = fVar2.f442760b;
                            int i26 = fVar2.f442761c;
                            int i27 = i26 + 1;
                            bArr[i26] = bM;
                            fVar2.f442761c = i27 + 1;
                            bArr[i27] = bM2;
                        }
                    }
                    f fVar3 = this.f442769m;
                    if (fVar3.f442761c == (fVar3.f442759a * 2) - 1) {
                        g();
                    }
                }
            }
        }
    }

    @Override // z8.h
    public boolean f() {
        return this.f442767k != this.f442768l;
    }

    @Override // z8.h, e8.e
    public void flush() {
        super.flush();
        this.f442767k = null;
        this.f442768l = null;
        this.f442770n = 0;
        this.f442766j = this.f442765i[0];
        i();
        this.f442769m = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void g() {
        boolean z16;
        int i16;
        int i17;
        int i18;
        f fVar = this.f442769m;
        if (fVar == null) {
            return;
        }
        int i19 = fVar.f442761c;
        int i26 = 2;
        boolean z17 = true;
        if (i19 == (fVar.f442759a * 2) - 1) {
            o oVar = this.f442763g;
            oVar.f278617a = fVar.f442760b;
            oVar.f278618b = 0;
            oVar.f278619c = 0;
            oVar.f278620d = i19;
            int i27 = 3;
            int iD = oVar.d(3);
            int iD2 = oVar.d(5);
            int i28 = 7;
            int i29 = 6;
            if (iD == 7) {
                oVar.f(2);
                iD += oVar.d(6);
            }
            if (iD2 != 0 && iD == this.f442764h) {
                boolean z18 = false;
                while (oVar.b() > 0) {
                    int iD3 = oVar.d(8);
                    if (iD3 != 16) {
                        if (iD3 <= 31) {
                            if (iD3 != 0) {
                                if (iD3 == i27) {
                                    this.f442767k = h();
                                } else if (iD3 != 8) {
                                    switch (iD3) {
                                        case 12:
                                            i();
                                            break;
                                        case 13:
                                            this.f442766j.a('\n');
                                            break;
                                        case 14:
                                            break;
                                        default:
                                            if (iD3 < 17 || iD3 > 23) {
                                                if (iD3 >= 24 && iD3 <= 31) {
                                                    oVar.f(16);
                                                    break;
                                                }
                                            } else {
                                                oVar.f(8);
                                                break;
                                            }
                                            break;
                                    }
                                } else {
                                    SpannableStringBuilder spannableStringBuilder = this.f442766j.f442738b;
                                    int length = spannableStringBuilder.length();
                                    if (length > 0) {
                                        spannableStringBuilder.delete(length - 1, length);
                                    }
                                }
                            }
                        } else if (iD3 <= 127) {
                            if (iD3 == 127) {
                                this.f442766j.a('\u266b');
                            } else {
                                this.f442766j.a((char) (iD3 & 255));
                            }
                            z18 = true;
                        } else {
                            if (iD3 <= 159) {
                                e[] eVarArr = this.f442765i;
                                switch (iD3) {
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                        z17 = true;
                                        z16 = false;
                                        int i36 = iD3 - 128;
                                        if (this.f442770n != i36) {
                                            this.f442770n = i36;
                                            this.f442766j = eVarArr[i36];
                                            break;
                                        }
                                        break;
                                    case 136:
                                        z17 = true;
                                        for (int i37 = 1; i37 <= 8; i37++) {
                                            if (oVar.c()) {
                                                e eVar = eVarArr[8 - i37];
                                                ((LinkedList) eVar.f442737a).clear();
                                                eVar.f442738b.clear();
                                                eVar.f442752p = -1;
                                                eVar.f442753q = -1;
                                                eVar.f442754r = -1;
                                                eVar.f442756t = -1;
                                                eVar.f442758v = 0;
                                            }
                                        }
                                        z16 = false;
                                        break;
                                    case 137:
                                        for (int i38 = 1; i38 <= 8; i38++) {
                                            if (oVar.c()) {
                                                eVarArr[8 - i38].f442740d = true;
                                            }
                                        }
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 138:
                                        for (int i39 = 1; i39 <= 8; i39++) {
                                            if (oVar.c()) {
                                                eVarArr[8 - i39].f442740d = false;
                                            }
                                        }
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 139:
                                        for (int i46 = 1; i46 <= 8; i46++) {
                                            if (oVar.c()) {
                                                eVarArr[8 - i46].f442740d = !r4.f442740d;
                                            }
                                        }
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 140:
                                        for (int i47 = 1; i47 <= 8; i47++) {
                                            if (oVar.c()) {
                                                eVarArr[8 - i47].d();
                                            }
                                        }
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 141:
                                        oVar.f(8);
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                    case 147:
                                    case 148:
                                    case u1.CTRL_INDEX /* 149 */:
                                    case 150:
                                    default:
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                                        i();
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 144:
                                        if (!this.f442766j.f442739c) {
                                            oVar.f(16);
                                            i27 = 3;
                                            z17 = true;
                                            z16 = false;
                                            break;
                                        } else {
                                            i27 = 3;
                                            this.f442766j.e(oVar.d(4), oVar.d(2), oVar.d(2), oVar.c(), oVar.c(), oVar.d(3), oVar.d(3));
                                            z17 = true;
                                            z16 = false;
                                        }
                                    case 145:
                                        if (this.f442766j.f442739c) {
                                            int iC = e.c(oVar.d(2), oVar.d(2), oVar.d(2), oVar.d(2));
                                            int iC2 = e.c(oVar.d(2), oVar.d(2), oVar.d(2), oVar.d(2));
                                            oVar.f(2);
                                            this.f442766j.f(iC, iC2, e.c(oVar.d(2), oVar.d(2), oVar.d(2), 0));
                                        } else {
                                            oVar.f(24);
                                        }
                                        i27 = 3;
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 146:
                                        if (this.f442766j.f442739c) {
                                            oVar.f(4);
                                            int iD4 = oVar.d(4);
                                            oVar.f(2);
                                            oVar.d(6);
                                            e eVar2 = this.f442766j;
                                            if (eVar2.f442758v != iD4) {
                                                eVar2.a('\n');
                                            }
                                            eVar2.f442758v = iD4;
                                        } else {
                                            oVar.f(16);
                                        }
                                        i27 = 3;
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 151:
                                        if (this.f442766j.f442739c) {
                                            int iC3 = e.c(oVar.d(2), oVar.d(2), oVar.d(2), oVar.d(2));
                                            oVar.d(2);
                                            e.c(oVar.d(2), oVar.d(2), oVar.d(2), 0);
                                            oVar.c();
                                            oVar.c();
                                            oVar.d(2);
                                            oVar.d(2);
                                            int iD5 = oVar.d(2);
                                            oVar.f(8);
                                            e eVar3 = this.f442766j;
                                            eVar3.f442751o = iC3;
                                            eVar3.f442748l = iD5;
                                        } else {
                                            oVar.f(32);
                                        }
                                        i27 = 3;
                                        z17 = true;
                                        z16 = false;
                                        break;
                                    case 152:
                                    case ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS /* 153 */:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case e0.CTRL_INDEX /* 159 */:
                                        int i48 = iD3 - 152;
                                        e eVar4 = eVarArr[i48];
                                        oVar.f(i26);
                                        boolean zC = oVar.c();
                                        boolean zC2 = oVar.c();
                                        oVar.c();
                                        int iD6 = oVar.d(i27);
                                        boolean zC3 = oVar.c();
                                        int iD7 = oVar.d(i28);
                                        int iD8 = oVar.d(8);
                                        int iD9 = oVar.d(4);
                                        int iD10 = oVar.d(4);
                                        oVar.f(i26);
                                        oVar.d(i29);
                                        oVar.f(i26);
                                        int iD11 = oVar.d(i27);
                                        int iD12 = oVar.d(i27);
                                        eVar4.f442739c = true;
                                        eVar4.f442740d = zC;
                                        eVar4.f442747k = zC2;
                                        eVar4.f442741e = iD6;
                                        eVar4.f442742f = zC3;
                                        eVar4.f442743g = iD7;
                                        eVar4.f442744h = iD8;
                                        eVar4.f442745i = iD9;
                                        int i49 = iD10 + 1;
                                        if (eVar4.f442746j != i49) {
                                            eVar4.f442746j = i49;
                                            while (true) {
                                                List list = eVar4.f442737a;
                                                if ((zC2 && ((LinkedList) list).size() >= eVar4.f442746j) || ((LinkedList) list).size() >= 15) {
                                                    ((LinkedList) list).remove(0);
                                                }
                                            }
                                        }
                                        if (iD11 != 0 && eVar4.f442749m != iD11) {
                                            eVar4.f442749m = iD11;
                                            int i56 = iD11 - 1;
                                            int i57 = e.C[i56];
                                            boolean z19 = e.B[i56];
                                            int i58 = e.f442736z[i56];
                                            int i59 = e.A[i56];
                                            int i66 = e.f442735y[i56];
                                            eVar4.f442751o = i57;
                                            eVar4.f442748l = i66;
                                        }
                                        if (iD12 != 0 && eVar4.f442750n != iD12) {
                                            eVar4.f442750n = iD12;
                                            int i67 = iD12 - 1;
                                            eVar4.e(0, 1, 1, false, false, e.E[i67], e.D[i67]);
                                            eVar4.f(e.f442733w, e.F[i67], e.f442734x);
                                        }
                                        if (this.f442770n != i48) {
                                            this.f442770n = i48;
                                            this.f442766j = eVarArr[i48];
                                        }
                                        i27 = 3;
                                        z17 = true;
                                        z16 = false;
                                        break;
                                }
                            } else {
                                z17 = true;
                                z16 = false;
                                if (iD3 <= 255) {
                                    this.f442766j.a((char) (iD3 & 255));
                                }
                                i16 = 7;
                                i17 = 2;
                                i18 = 6;
                            }
                            z18 = z17;
                            i16 = 7;
                            i17 = 2;
                            i18 = 6;
                        }
                        i17 = i26;
                        i18 = i29;
                        z17 = true;
                        i16 = i28;
                        z16 = false;
                    } else {
                        z16 = false;
                        int iD13 = oVar.d(8);
                        if (iD13 <= 31) {
                            i16 = 7;
                            if (iD13 > 7) {
                                if (iD13 <= 15) {
                                    oVar.f(8);
                                } else if (iD13 <= 23) {
                                    oVar.f(16);
                                } else if (iD13 <= 31) {
                                    oVar.f(24);
                                }
                            }
                        } else {
                            i16 = 7;
                            if (iD13 <= 127) {
                                if (iD13 == 32) {
                                    this.f442766j.a(' ');
                                } else if (iD13 == 33) {
                                    this.f442766j.a('\u00a0');
                                } else if (iD13 == 37) {
                                    this.f442766j.a('\u2026');
                                } else if (iD13 == 42) {
                                    this.f442766j.a('\u0160');
                                } else if (iD13 == 44) {
                                    this.f442766j.a('\u0152');
                                } else if (iD13 == 63) {
                                    this.f442766j.a('\u0178');
                                } else if (iD13 == 57) {
                                    this.f442766j.a('\u2122');
                                } else if (iD13 == 58) {
                                    this.f442766j.a('\u0161');
                                } else if (iD13 == 60) {
                                    this.f442766j.a('\u0153');
                                } else if (iD13 != 61) {
                                    switch (iD13) {
                                        case 48:
                                            this.f442766j.a('\u2588');
                                            break;
                                        case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                                            this.f442766j.a('\u2018');
                                            break;
                                        case 50:
                                            this.f442766j.a('\u2019');
                                            break;
                                        case 51:
                                            this.f442766j.a('\u201c');
                                            break;
                                        case 52:
                                            this.f442766j.a('\u201d');
                                            break;
                                        case 53:
                                            this.f442766j.a('\u2022');
                                            break;
                                        default:
                                            switch (iD13) {
                                                case 118:
                                                    this.f442766j.a('\u215b');
                                                    break;
                                                case 119:
                                                    this.f442766j.a('\u215c');
                                                    break;
                                                case 120:
                                                    this.f442766j.a('\u215d');
                                                    break;
                                                case 121:
                                                    this.f442766j.a('\u215e');
                                                    break;
                                                case 122:
                                                    this.f442766j.a('\u2502');
                                                    break;
                                                case 123:
                                                    this.f442766j.a('\u2510');
                                                    break;
                                                case 124:
                                                    this.f442766j.a('\u2514');
                                                    break;
                                                case 125:
                                                    this.f442766j.a('\u2500');
                                                    break;
                                                case 126:
                                                    this.f442766j.a('\u2518');
                                                    break;
                                                case 127:
                                                    this.f442766j.a('\u250c');
                                                    break;
                                            }
                                    }
                                } else {
                                    this.f442766j.a('\u2120');
                                }
                                z18 = z17;
                            } else if (iD13 > 159) {
                                i17 = 2;
                                i18 = 6;
                                if (iD13 <= 255) {
                                    if (iD13 == 160) {
                                        this.f442766j.a('\u33c4');
                                    } else {
                                        this.f442766j.a('_');
                                    }
                                    z18 = z17;
                                }
                            } else if (iD13 <= 135) {
                                oVar.f(32);
                            } else if (iD13 <= 143) {
                                oVar.f(40);
                            } else if (iD13 <= 159) {
                                i17 = 2;
                                oVar.f(2);
                                i18 = 6;
                                oVar.f(oVar.d(6) * 8);
                            }
                        }
                        i17 = 2;
                        i18 = 6;
                    }
                    i28 = i16;
                    i26 = i17;
                    i29 = i18;
                }
                if (z18) {
                    this.f442767k = h();
                }
            }
        }
        this.f442769m = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List h() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z8.g.h():java.util.List");
    }

    public final void i() {
        for (int i16 = 0; i16 < 8; i16++) {
            this.f442765i[i16].d();
        }
    }
}
