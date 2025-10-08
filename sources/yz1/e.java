package yz1;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.t1;
import com.tencent.mm.sdk.platformtools.x8;
import vz1.c3;
import vz1.u3;
import wq4.a96;
import wq4.al0;
import wq4.bl0;
import wq4.cl0;
import wq4.em0;
import wq4.il0;
import wq4.jl0;
import wq4.ll0;
import wq4.lm0;
import wq4.om2;
import wq4.rh4;
import wq4.s12;
import wq4.sl0;
import wq4.um2;
import wq4.vp3;
import wq4.wk0;
import wq4.wm2;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class e {
    public static final zk0 a(d dataItem) {
        Integer numG;
        Integer numG2;
        g gVarK;
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        zk0 zk0Var = new zk0();
        zk0Var.k0(dataItem.U());
        zk0Var.f416116w1 = dataItem.Q();
        zk0Var.f416119x1 = true;
        zk0Var.h0(dataItem.D());
        zk0Var.w0(dataItem.e0());
        zk0Var.m0(dataItem.t());
        zk0Var.j0(dataItem.J());
        zk0Var.l0(dataItem.C());
        zk0Var.R0(dataItem.R());
        zk0Var.p0(dataItem.x());
        zk0Var.g0(dataItem.s());
        zk0Var.f416097o = dataItem.getThumbWidth();
        zk0Var.f416099p = true;
        zk0Var.f416103q = dataItem.s0();
        zk0Var.f416105r = true;
        zk0Var.e0(dataItem.o());
        zk0Var.d0(dataItem.m());
        zk0Var.f0(dataItem.r());
        zk0Var.f416115w = dataItem.p();
        zk0Var.f416117x = true;
        zk0Var.r0(dataItem.X());
        zk0Var.N0(dataItem.r0());
        zk0Var.G0(dataItem.i0());
        zk0Var.M0(dataItem.n0());
        zk0Var.H0(dataItem.j0());
        zk0Var.L0(dataItem.m0());
        zk0Var.s0(dataItem.y());
        zk0Var.t0(dataItem.c0());
        zk0Var.v0(dataItem.d0());
        zk0Var.u0(dataItem.b0());
        zk0Var.Q0(dataItem.u0());
        zk0Var.v0(dataItem.d0());
        zk0Var.P0(dataItem.w0());
        zk0Var.O0(dataItem.v0());
        zk0Var.W0(dataItem.p0());
        zk0Var.f416122y1 = dataItem.P();
        zk0Var.f416124z1 = true;
        zk0Var.n0(dataItem.L());
        zk0Var.o0(dataItem.O());
        zk0Var.c0(dataItem.k());
        zk0Var.K0(dataItem.l0());
        h hVarH0 = dataItem.h0();
        if (hVarH0 != null && (gVarK = hVarH0.k()) != null) {
            zk0Var.E0(gVarK.toXml());
            u3 u3Var = (u3) n0.c(u3.class);
            String str = zk0Var.Q1;
            kotlin.jvm.internal.o.f(str, "getRecordInfo(...)");
            zk0Var.f416102p2 = ((t1) u3Var).da(str);
        }
        zk0Var.y0(dataItem.f0());
        zk0Var.x0(dataItem.a0());
        zk0Var.f416075b2 = dataItem.k0();
        zk0Var.f416076c2 = true;
        zk0Var.f416096n2 = dataItem.getFileType();
        zk0Var.f416098o2 = true;
        zk0Var.f416092l2 = dataItem.t0();
        zk0Var.f416094m2 = true;
        e0 e0VarO0 = dataItem.o0();
        if (e0VarO0 != null) {
            cl0 cl0Var = new cl0();
            cl0Var.f396531d = e0VarO0.r();
            cl0Var.f396532e = e0VarO0.p();
            cl0Var.f396535h = e0VarO0.o();
            cl0Var.f396533f = e0VarO0.t();
            cl0Var.f396534g = e0VarO0.s();
            cl0Var.f396537m = e0VarO0.k();
            cl0Var.f396538n = e0VarO0.m();
            zk0Var.F1 = cl0Var;
        }
        zk0Var.A1 = new al0();
        i iVarK = dataItem.K();
        if (iVarK != null) {
            al0 al0Var = zk0Var.A1;
            bl0 bl0Var = new bl0();
            bl0Var.m(iVarK.getSourceType());
            bl0Var.f395668m = iVarK.getSourceId();
            bl0Var.f395669n = true;
            bl0Var.i(iVarK.o());
            bl0Var.o(iVarK.s());
            bl0Var.k(iVarK.r());
            bl0Var.f395674s = iVarK.getMsgId();
            bl0Var.f395675t = true;
            bl0Var.f395676u = iVarK.m();
            bl0Var.f395677v = true;
            bl0Var.f(iVarK.getAppId());
            bl0Var.j(iVarK.getLink());
            bl0Var.g(iVarK.k());
            bl0Var.D = iVarK.p();
            bl0Var.E = true;
            al0Var.f394860d = bl0Var;
        }
        f fVarE = dataItem.E();
        if (fVarE != null) {
            al0 al0Var2 = zk0Var.A1;
            il0 il0Var = new il0();
            il0Var.w(fVarE.o());
            il0Var.x(fVarE.p());
            il0Var.y(fVarE.r());
            il0Var.G(fVarE.x());
            il0Var.E(fVarE.getPoiName());
            il0Var.D(fVarE.getPoiId());
            il0Var.A(fVarE.t());
            il0Var.z(fVarE.s());
            il0Var.B(fVarE.u());
            il0Var.C(fVarE.w());
            il0Var.u(fVarE.y() == 1);
            il0Var.s(fVarE.k());
            il0Var.t(fVarE.m());
            al0Var2.f394861e = il0Var;
        }
        j0 j0VarW = dataItem.W();
        if (j0VarW != null) {
            oh5.l lVarA = k0.a(j0VarW);
            al0 al0Var3 = zk0Var.A1;
            al0Var3.f394862f = (lm0) lVarA.f319907d;
            al0Var3.f394876w = (jl0) lVarA.f319908e;
        }
        a0 a0VarH = dataItem.H();
        if (a0VarH != null) {
            al0 al0Var4 = zk0Var.A1;
            sl0 sl0Var = new sl0();
            sl0Var.i(a0VarH.getType());
            sl0Var.g(a0VarH.p());
            sl0Var.d(a0VarH.k());
            sl0Var.f(a0VarH.o());
            sl0Var.e(a0VarH.m());
            al0Var4.f394863g = sl0Var;
        }
        h0 h0VarS = dataItem.S();
        if (h0VarS != null) {
            zk0Var.A1.f394864h = i0.a(h0VarS);
        }
        y yVarG = dataItem.G();
        if (yVarG != null) {
            al0 al0Var5 = zk0Var.A1;
            ll0 ll0Var = new ll0();
            ll0Var.f404200e = yVarG.m();
            ll0Var.f404199d = yVarG.k();
            al0Var5.f394874u = ll0Var;
        }
        a aVarU = dataItem.u();
        if (aVarU != null) {
            zk0Var.A1.f394875v = b.a(aVarU);
        }
        x xVarG0 = dataItem.g0();
        if (xVarG0 != null) {
            al0 al0Var6 = zk0Var.A1;
            g0 g0VarY0 = dataItem.y0();
            rh4 rh4Var = new rh4();
            rh4Var.set(0, xVarG0.A());
            rh4Var.set(1, xVarG0.z());
            rh4Var.set(2, xVarG0.x());
            rh4Var.set(3, xVarG0.y());
            rh4Var.set(4, xVarG0.B());
            rh4Var.set(5, xVarG0.k());
            rh4Var.set(6, xVarG0.o());
            rh4Var.set(7, xVarG0.u());
            rh4Var.set(8, Long.valueOf(xVarG0.r()));
            rh4Var.set(9, xVarG0.p());
            rh4Var.set(10, Integer.valueOf(xVarG0.t()));
            rh4Var.set(11, xVarG0.s());
            rh4Var.set(12, xVarG0.w());
            rh4Var.set(17, xVarG0.m());
            if (g0VarY0 != null) {
                rh4Var.set(18, Integer.valueOf(g0VarY0.m()));
                rh4Var.set(19, g0VarY0.k());
                rh4Var.set(20, g0VarY0.getListenId());
            }
            al0Var6.C = rh4Var;
        }
        f0 f0VarX0 = dataItem.x0();
        if (f0VarX0 != null) {
            al0 al0Var7 = zk0Var.A1;
            a96 a96Var = new a96();
            a96Var.f394557d = f0VarX0.getType();
            a96Var.f394559f = f0VarX0.k();
            a96Var.f394558e = f0VarX0.m();
            al0Var7.G = a96Var;
        }
        dn4.l lVarZ = dataItem.Z();
        if (lVarZ != null) {
            zk0Var.A1.f394878y = c3.b(lVarZ);
        }
        l lVarY = dataItem.Y();
        if (lVarY != null) {
            zk0Var.A1.f394859J = m.a(lVarY);
        }
        c cVarW = dataItem.w();
        if (cVarW != null) {
            al0 al0Var8 = zk0Var.A1;
            jl0 jl0Var = new jl0();
            jl0Var.f402509m = cVarW.s();
            jl0Var.f402516t = cVarW.u();
            jl0Var.f402515s = cVarW.o();
            jl0Var.f402510n = cVarW.r();
            jl0Var.f402511o = cVarW.p();
            jl0Var.f402514r = cVarW.k();
            jl0Var.f402505f = cVarW.w();
            jl0Var.f402506g = cVarW.t();
            jl0Var.f402508i = cVarW.m();
            al0Var8.f394877x = jl0Var;
        }
        o oVarA = dataItem.A();
        if (oVarA != null) {
            al0 al0Var9 = zk0Var.A1;
            s12 s12Var = new s12();
            s12Var.set(0, oVarA.B());
            s12Var.set(1, oVarA.getFinderUsername());
            s12Var.set(2, oVarA.D());
            s12Var.set(3, oVarA.getNickname());
            s12Var.set(4, oVarA.t());
            p pVarM = oVarA.M();
            s12Var.set(5, pVarM != null ? pVarM.getCoverUrl() : null);
            p pVarM2 = oVarA.M();
            s12Var.set(7, Float.valueOf(pVarM2 != null ? pVarM2.getHeight() : 0.0f));
            p pVarM3 = oVarA.M();
            s12Var.set(6, Float.valueOf(pVarM3 != null ? pVarM3.getWidth() : 0.0f));
            s12Var.set(11, oVarA.getHeadUrl());
            s12Var.set(12, oVarA.C());
            s12Var.set(13, Integer.valueOf(oVarA.getLiveStatus()));
            s12Var.set(15, Integer.valueOf(oVarA.getSourceType()));
            String strK = oVarA.K();
            int iIntValue = (strK == null || (numG2 = wk5.h0.g(strK)) == null) ? 0 : numG2.intValue();
            if (s12Var.getInteger(15) == 0 && iIntValue != 0) {
                s12Var.set(15, Integer.valueOf(iIntValue));
            }
            s12Var.set(18, Integer.valueOf(oVarA.getAuthIconType()));
            String strK2 = oVarA.k();
            int iIntValue2 = (strK2 == null || (numG = wk5.h0.g(strK2)) == null) ? 0 : numG.intValue();
            if (s12Var.getInteger(18) == 0 && iIntValue2 != 0) {
                s12Var.set(18, Integer.valueOf(iIntValue2));
            }
            s12Var.set(17, oVarA.getAuthIconUrl());
            s12Var.set(19, Integer.valueOf(oVarA.m()));
            s12Var.set(20, oVarA.getBizUsername());
            s12Var.set(21, oVarA.getBizNickname());
            s12Var.set(22, Integer.valueOf(oVarA.p()));
            s12Var.set(25, oVarA.J());
            s12Var.set(26, oVarA.L());
            s12Var.set(27, oVarA.o());
            s12Var.set(28, oVarA.P());
            s12Var.set(29, oVarA.z());
            s12Var.set(30, oVarA.x());
            s12Var.set(31, oVarA.y());
            s12Var.set(32, oVarA.O());
            s12Var.set(33, oVarA.A());
            s12Var.set(34, oVarA.S());
            s12Var.set(35, Integer.valueOf(oVarA.s()));
            s12Var.set(36, oVarA.r());
            s12Var.set(38, Integer.valueOf(oVarA.H()));
            s12Var.set(39, Integer.valueOf(oVarA.Q()));
            s12Var.set(40, oVarA.U());
            s12Var.set(41, oVarA.G());
            s12Var.set(42, oVarA.w());
            s12Var.set(44, Integer.valueOf(oVarA.R()));
            if (s12Var.getInteger(13) != 1 && s12Var.getInteger(13) != 2) {
                s12Var.set(13, 1);
            }
            s12Var.set(14, Integer.valueOf(oVarA.getExtFlag()));
            s12Var.set(16, oVarA.u());
            vp3 vp3Var = new vp3();
            n nVarE = oVarA.E();
            vp3Var.set(0, nVarE != null ? nVarE.k() : null);
            n nVarE2 = oVarA.E();
            vp3Var.set(1, nVarE2 != null ? nVarE2.m() : null);
            s12Var.set(43, vp3Var);
            al0Var9.f394879z = s12Var;
        }
        r rVarZ = dataItem.z();
        if (rVarZ != null) {
            zk0Var.A1.E = s.a(rVarZ);
        }
        r rVarB = dataItem.B();
        if (rVarB != null) {
            zk0Var.A1.D = s.a(rVarB);
        }
        String strM = dataItem.M();
        if (strM != null) {
            zk0Var.J0(strM);
        }
        return zk0Var;
    }

    public static final d b(zk0 originDataItem) {
        String str;
        n nVar;
        String str2;
        j0 j0VarW;
        j0 j0VarW2;
        String str3;
        al0 al0Var;
        lm0 lm0Var;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        kotlin.jvm.internal.o.g(originDataItem, "originDataItem");
        d dVar = new d();
        if (originDataItem.f416073J) {
            dVar.d1(originDataItem.I);
        }
        if (originDataItem.f416119x1) {
            dVar.a1(originDataItem.f416116w1);
        }
        if (originDataItem.U && (str24 = originDataItem.T) != null) {
            dVar.Q0(str24);
        }
        if (originDataItem.H1 && (str23 = originDataItem.G1) != null) {
            dVar.n1(str23);
        }
        if (originDataItem.P1) {
            dVar.H0(originDataItem.O1);
        }
        if (originDataItem.f416101p1 && (str22 = originDataItem.f416091l1) != null) {
            dVar.U0(str22);
        }
        if (originDataItem.L && (str21 = originDataItem.K) != null) {
            dVar.P0(str21);
        }
        if (originDataItem.f416079e && (str20 = originDataItem.f416077d) != null) {
            dVar.b1(str20);
        }
        if (originDataItem.f416083g && (str19 = originDataItem.f416081f) != null) {
            dVar.K0(str19);
        }
        if (originDataItem.f416087i && (str18 = originDataItem.f416085h) != null) {
            dVar.G0(str18);
        }
        if (originDataItem.f416099p) {
            dVar.F1(originDataItem.f416097o);
        }
        if (originDataItem.f416105r) {
            dVar.A1(originDataItem.f416103q);
        }
        if (originDataItem.f416109t && (str17 = originDataItem.f416107s) != null) {
            dVar.C0(str17);
        }
        if (originDataItem.f416113v && (str16 = originDataItem.f416111u) != null) {
            dVar.B0(str16);
        }
        if (originDataItem.f416087i && (str15 = originDataItem.f416085h) != null) {
            dVar.G0(str15);
        }
        if (originDataItem.f416095n && (str14 = originDataItem.f416093m) != null) {
            dVar.E0(str14);
        }
        if (originDataItem.f416117x) {
            dVar.D0(originDataItem.f416115w);
        }
        if (originDataItem.f416123z) {
            dVar.f1(originDataItem.f416120y);
        }
        if (originDataItem.B && (str13 = originDataItem.A) != null) {
            dVar.z1(str13);
        }
        if (originDataItem.f416080e2 && (str12 = originDataItem.f416078d2) != null) {
            dVar.r1(str12);
        }
        if (originDataItem.f416084g2 && (str11 = originDataItem.f416082f2) != null) {
            dVar.s1(str11);
        }
        if (originDataItem.D && (str10 = originDataItem.C) != null) {
            dVar.v1(str10);
        }
        if (originDataItem.F && (str9 = originDataItem.E) != null) {
            dVar.w1(str9);
        }
        if (originDataItem.H && (str8 = originDataItem.G) != null) {
            dVar.L0(str8);
        }
        if (originDataItem.N && (str7 = originDataItem.M) != null) {
            dVar.l1(str7);
        }
        if (originDataItem.Q && (str6 = originDataItem.P) != null) {
            dVar.m1(str6);
        }
        if (originDataItem.S) {
            dVar.k1(originDataItem.R);
        }
        if (originDataItem.Y && (str5 = originDataItem.X) != null) {
            dVar.C1(str5);
        }
        if (originDataItem.f416100p0 && (str4 = originDataItem.Z) != null) {
            dVar.E1(str4);
        }
        if (originDataItem.f416121y0) {
            dVar.D1(originDataItem.f416118x0);
        }
        if (originDataItem.f416106r1) {
            dVar.y1(originDataItem.f416104q1);
        }
        if (originDataItem.f416124z1) {
            dVar.Z0(originDataItem.f416122y1);
        }
        if (originDataItem.C1) {
            dVar.W0(originDataItem.B1);
        }
        if (originDataItem.E1) {
            dVar.Y0(originDataItem.D1);
        }
        if (originDataItem.L1 && originDataItem.K1 != null && ((al0Var = originDataItem.A1) == null || (lm0Var = al0Var.f394862f) == null || lm0Var.computeSize() == 0)) {
            dVar.A0(originDataItem.K1);
        }
        if (originDataItem.J1 && (str3 = originDataItem.I1) != null) {
            dVar.u1(str3);
        }
        if (originDataItem.R1 && originDataItem.Q1 != null) {
            g gVar = new g();
            String strR = originDataItem.Q1;
            kotlin.jvm.internal.o.f(strR, "getRecordInfo(...)");
            if (dVar.U() != 35) {
                strR = wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.r(strR, "cdndataurl", "cdn_dataurl", false), "cdndatakey", "cdn_datakey", false), "cdnthumburl", "cdn_thumburl", false), "cdnthumbkey", "cdn_thumbkey", false), "datasize", "fullsize", false), "thumbsize", "thumbfullsize", false), "sourcename", "datasrcname", false), "sourcetime", "datasrctime", false), "streamlowbandurl", "stream_lowbandurl", false), "streamdataurl", "stream_dataurl", false), "streamweburl", "stream_weburl", false), "sourceheadurl", "datasrcheadurl", false);
            }
            gVar.fromXml(strR);
            h hVar = new h();
            hVar.m(gVar);
            dVar.q1(hVar);
            for (d dVar2 : gVar.k()) {
                if (dVar2.W() != null) {
                    j0 j0VarW3 = dVar2.W();
                    if (x8.K0(j0VarW3 != null ? j0VarW3.z() : null)) {
                        j0 j0VarW4 = dVar2.W();
                        if (!x8.K0(j0VarW4 != null ? j0VarW4.A() : null) && (j0VarW2 = dVar2.W()) != null) {
                            j0 j0VarW5 = dVar2.W();
                            j0VarW2.P(j0VarW5 != null ? j0VarW5.A() : null);
                        }
                    }
                    j0 j0VarW6 = dVar2.W();
                    if (x8.K0(j0VarW6 != null ? j0VarW6.x() : null)) {
                        j0 j0VarW7 = dVar2.W();
                        if (!x8.K0(j0VarW7 != null ? j0VarW7.r() : null) && (j0VarW = dVar2.W()) != null) {
                            j0 j0VarW8 = dVar2.W();
                            j0VarW.M(j0VarW8 != null ? j0VarW8.r() : null);
                        }
                    }
                }
            }
        }
        if (originDataItem.f416088i2 && (str2 = originDataItem.f416086h2) != null) {
            dVar.o1(str2);
        }
        if (originDataItem.f416090k2) {
            dVar.j1(originDataItem.f416089j2);
        }
        if (originDataItem.f416076c2) {
            dVar.t1(originDataItem.f416075b2);
        }
        if (originDataItem.f416098o2) {
            dVar.g1(originDataItem.f416096n2);
        }
        if (originDataItem.f416094m2) {
            dVar.B1(originDataItem.f416092l2);
        }
        cl0 cl0Var = originDataItem.F1;
        if (cl0Var != null) {
            e0 e0Var = new e0();
            e0Var.z(cl0Var.f396531d);
            e0Var.y(cl0Var.f396532e);
            e0Var.x(cl0Var.f396535h);
            e0Var.B(cl0Var.f396533f);
            e0Var.A(cl0Var.f396534g);
            e0Var.u(cl0Var.f396537m);
            e0Var.w(cl0Var.f396538n);
            dVar.x1(e0Var);
        }
        al0 al0Var2 = originDataItem.A1;
        if (al0Var2 != null) {
            bl0 bl0Var = al0Var2.f394860d;
            if (bl0Var != null && bl0Var.computeSize() != 0) {
                i iVar = new i();
                if (bl0Var.f395663e) {
                    iVar.D(bl0Var.f395662d);
                }
                if (bl0Var.f395669n) {
                    iVar.C(bl0Var.f395668m);
                }
                if (bl0Var.f395665g) {
                    iVar.x(bl0Var.f395664f);
                }
                if (bl0Var.f395667i) {
                    iVar.E(bl0Var.f395666h);
                }
                if (bl0Var.f395671p) {
                    iVar.B(bl0Var.f395670o);
                }
                if (bl0Var.f395675t) {
                    iVar.A(bl0Var.f395674s);
                }
                if (bl0Var.f395677v) {
                    iVar.w(bl0Var.f395676u);
                }
                if (bl0Var.f395679x) {
                    iVar.t(bl0Var.f395678w);
                }
                if (bl0Var.f395681z) {
                    iVar.z(bl0Var.f395680y);
                }
                if (bl0Var.C) {
                    iVar.u(bl0Var.B);
                }
                if (bl0Var.E) {
                    iVar.y(bl0Var.D);
                }
                dVar.V0(iVar);
            }
            il0 il0Var = al0Var2.f394861e;
            if (il0Var != null && il0Var.computeSize() != 0) {
                f fVar = new f();
                if (il0Var.f401694n) {
                    fVar.C(il0Var.f401693m);
                }
                if (il0Var.f401690g) {
                    fVar.D(il0Var.f401689f);
                }
                if (il0Var.f401688e) {
                    fVar.E(il0Var.f401687d);
                }
                if (il0Var.f401692i) {
                    fVar.O(il0Var.f401691h);
                }
                if (il0Var.f401696p) {
                    fVar.K(il0Var.f401695o);
                }
                if (il0Var.f401698r) {
                    fVar.J(il0Var.f401697q);
                }
                if (il0Var.f401700t) {
                    fVar.H(il0Var.f401699s);
                }
                if (il0Var.f401702v) {
                    fVar.G(il0Var.f401701u);
                }
                if (il0Var.f401704x) {
                    fVar.L(il0Var.f401703w);
                }
                if (il0Var.f401706z) {
                    fVar.M(il0Var.f401705y);
                }
                if (il0Var.B) {
                    fVar.B(il0Var.A ? 1 : 0);
                }
                if (il0Var.D) {
                    fVar.z(il0Var.C);
                }
                if (il0Var.F) {
                    fVar.A(il0Var.E);
                }
                dVar.R0(fVar);
            }
            lm0 lm0Var2 = al0Var2.f394862f;
            if (lm0Var2 != null && lm0Var2.computeSize() != 0) {
                dVar.e1(k0.b(lm0Var2, al0Var2.f394876w));
            }
            sl0 sl0Var = al0Var2.f394863g;
            if (sl0Var != null && sl0Var.computeSize() != 0) {
                dVar.T0(b0.a(sl0Var));
            }
            em0 em0Var = al0Var2.f394864h;
            if (em0Var != null && em0Var.computeSize() != 0) {
                dVar.c1(i0.b(em0Var));
            }
            ll0 ll0Var = al0Var2.f394874u;
            if (ll0Var != null && ll0Var.computeSize() != 0) {
                y yVar = new y();
                yVar.p(ll0Var.f404200e);
                yVar.o(ll0Var.f404199d);
                dVar.S0(yVar);
            }
            wk0 wk0Var = al0Var2.f394875v;
            if (wk0Var != null && wk0Var.computeSize() != 0) {
                dVar.I0(b.b(wk0Var));
            }
            rh4 rh4Var = al0Var2.C;
            if (rh4Var != null && rh4Var.computeSize() != 0) {
                x xVar = new x();
                xVar.R(x8.p(rh4Var.getString(0)));
                xVar.Q(x8.p(rh4Var.getString(1)));
                xVar.O(x8.p(rh4Var.getString(2)));
                xVar.P(x8.p(rh4Var.getString(3)));
                xVar.S(x8.p(rh4Var.getString(4)));
                xVar.C(x8.p(rh4Var.getString(5)));
                String string = rh4Var.getString(6);
                if (string == null) {
                    string = "";
                }
                xVar.E(string);
                xVar.L(x8.p(rh4Var.getString(7)));
                xVar.H(rh4Var.getLong(8));
                String string2 = rh4Var.getString(9);
                if (string2 == null) {
                    string2 = "";
                }
                xVar.G(string2);
                xVar.K(rh4Var.getInteger(10));
                xVar.J(x8.p(rh4Var.getString(11)));
                xVar.M(x8.p(rh4Var.getString(12)));
                xVar.D(x8.p(rh4Var.getString(17)));
                dVar.p1(xVar);
                g0 g0Var = new g0();
                g0Var.r(rh4Var.getInteger(18));
                g0Var.p(rh4Var.getString(19));
                g0Var.o(rh4Var.getString(20));
                dVar.H1(g0Var);
            }
            a96 a96Var = al0Var2.G;
            if (a96Var != null && a96Var.computeSize() != 0) {
                f0 f0Var = new f0();
                f0Var.r(a96Var.f394557d);
                f0Var.o(a96Var.f394559f);
                f0Var.p(a96Var.f394558e);
                dVar.G1(f0Var);
            }
            um2 um2Var = al0Var2.f394878y;
            if (um2Var != null) {
                dVar.i1(c3.a(um2Var));
            }
            om2 om2Var = al0Var2.f394859J;
            if (om2Var != null) {
                dVar.h1(m.b(om2Var));
            }
            jl0 jl0Var = al0Var2.f394877x;
            if (jl0Var != null) {
                c cVar = new c();
                cVar.C(jl0Var.f402509m);
                cVar.E(jl0Var.f402516t);
                cVar.z(jl0Var.f402515s);
                cVar.B(jl0Var.f402510n);
                cVar.A(jl0Var.f402511o);
                cVar.x(jl0Var.f402514r);
                cVar.G(jl0Var.f402505f);
                cVar.D(jl0Var.f402506g);
                cVar.y(jl0Var.f402508i);
                dVar.J0(cVar);
            }
            s12 s12Var = al0Var2.f394879z;
            if (s12Var != null) {
                o oVar = new o();
                oVar.o0(s12Var.getString(0));
                oVar.s0(s12Var.getString(1));
                oVar.r0(s12Var.getString(2));
                oVar.D0(s12Var.getString(3));
                oVar.g0(s12Var.getString(4));
                oVar.p0(s12Var.getString(12));
                oVar.t0(s12Var.getString(11));
                oVar.n0(s12Var.getInteger(14));
                p pVar = new p();
                pVar.k(s12Var.getString(5));
                pVar.m(s12Var.getFloat(7));
                pVar.o(s12Var.getFloat(6));
                oVar.C0(pVar);
                oVar.A0(s12Var.getInteger(13));
                oVar.J0(s12Var.getInteger(15));
                oVar.y0(String.valueOf(s12Var.getInteger(15)));
                oVar.h0(s12Var.getString(16));
                oVar.W(s12Var.getInteger(18));
                oVar.X(String.valueOf(s12Var.getInteger(18)));
                oVar.Y(s12Var.getString(17));
                oVar.Z(s12Var.getInteger(19));
                oVar.b0(s12Var.getString(20));
                oVar.a0(s12Var.getString(21));
                oVar.d0(s12Var.getInteger(22));
                oVar.x0(s12Var.getString(25));
                oVar.B0(s12Var.getString(26));
                oVar.c0(s12Var.getString(27));
                oVar.G0(s12Var.getString(28));
                oVar.l0(s12Var.getString(29));
                oVar.j0(s12Var.getString(30));
                oVar.k0(s12Var.getString(31));
                oVar.E0(s12Var.getString(32));
                oVar.m0(s12Var.getString(33));
                oVar.K0(s12Var.getString(34));
                oVar.f0(s12Var.getInteger(35));
                oVar.e0(s12Var.getString(36));
                oVar.H0(s12Var.getInteger(39));
                oVar.L0(s12Var.getString(40));
                oVar.w0(s12Var.getInteger(38));
                oVar.v0(s12Var.getString(41));
                oVar.i0(s12Var.getString(42));
                oVar.I0(s12Var.getInteger(44));
                vp3 vp3Var = (vp3) s12Var.getCustom(43);
                if (vp3Var != null) {
                    nVar = new n();
                    nVar.o(vp3Var.getString(0));
                    nVar.p(vp3Var.getString(1));
                } else {
                    nVar = null;
                }
                oVar.u0(nVar);
                dVar.N0(oVar);
            }
            wm2 wm2Var = al0Var2.E;
            if (wm2Var != null) {
                dVar.M0(s.b(wm2Var));
            }
            wm2 wm2Var2 = al0Var2.D;
            if (wm2Var2 != null) {
                dVar.O0(s.b(wm2Var2));
            }
            if (originDataItem.f416074a2 && (str = originDataItem.Z1) != null) {
                dVar.X0(str);
            }
        }
        return dVar;
    }
}
