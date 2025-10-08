package yc2;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveEntranceLogStruct;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class b implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f433757a;

    public b(d dVar) {
        this.f433757a = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(yc2.d0 r11, boolean r12) {
        /*
            r10 = this;
            java.lang.String r0 = "liveFeed"
            kotlin.jvm.internal.o.g(r11, r0)
            sf2.j5 r0 = r11.f433802a
            boolean r1 = r0 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            java.lang.String r2 = "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed"
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1f
            md2.j4 r5 = md2.j4.f304079a
            kotlin.jvm.internal.o.e(r0, r2)
            r6 = r0
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r6 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r6
            boolean r5 = r5.C(r6)
            if (r5 == 0) goto L1f
            r5 = r3
            goto L20
        L1f:
            r5 = r4
        L20:
            boolean r6 = r0 instanceof sf2.k1
            if (r6 == 0) goto L28
            yc2.u1 r6 = yc2.u1.f434597t
            r11.f433808g = r6
        L28:
            boolean r6 = r11.f433814m
            if (r6 != 0) goto L3b
            if (r5 != 0) goto L3b
            yc2.c0 r5 = yc2.c0.f433765e
            yc2.c0 r6 = r11.f433812k
            if (r6 == r5) goto L3b
            boolean r5 = r11.f433813l
            if (r5 == 0) goto L39
            goto L3b
        L39:
            r5 = r4
            goto L3c
        L3b:
            r5 = r3
        L3c:
            if (r5 != 0) goto L57
            if (r12 == 0) goto L57
            if (r1 == 0) goto L57
            kotlin.jvm.internal.o.e(r0, r2)
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r0 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r0
            b32.s1 r12 = r0.getContact()
            if (r12 == 0) goto L52
            int r12 = r12.field_liveStatus
            if (r12 != r3) goto L52
            r4 = r3
        L52:
            yc2.u1 r12 = yc2.u1.f434587g
            r11.f433808g = r12
            r5 = r4
        L57:
            if (r5 == 0) goto Lb9
            yc2.d r12 = r10.f433757a
            r12.getClass()
            yc2.u1 r0 = r11.f433808g
            long r0 = r0.f434604d
            yc2.u1 r2 = yc2.u1.f434585e
            r4 = 3
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto Lb6
            x52.nl r0 = x52.nl.f420402a
            o32.g r0 = r0.e()
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r3) goto Lb6
            sf2.i2 r12 = sf2.m2.f355463f
            sf2.m2 r2 = r12.a()
            r3 = 1
            sf2.m2 r12 = r12.a()
            r12.getClass()
            java.lang.String r12 = "commentScene"
            java.lang.String r0 = r11.f433809h
            kotlin.jvm.internal.o.g(r0, r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            long r4 = r11.f433806e
            r12.append(r4)
            r4 = 35
            r12.append(r4)
            r12.append(r0)
            java.lang.String r4 = r12.toString()
            sf2.k2 r5 = new sf2.k2
            r5.<init>(r11, r1)
            r6 = 0
            r7 = 0
            r8 = 24
            r9 = 0
            sf2.m2.i(r2, r3, r4, r5, r6, r7, r8, r9)
            goto Lb9
        Lb6:
            r12.h(r11, r1)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.b.a(yc2.d0, boolean):void");
    }

    public void b(f0 feed, boolean z16) {
        String username;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (feed.f433854f) {
            d dVar = this.f433757a;
            dVar.getClass();
            FinderLiveEntranceLogStruct finderLiveEntranceLogStruct = new FinderLiveEntranceLogStruct();
            h0 h0Var = (h0) bv4.n0.c(h0.class);
            FinderContact finderContact = (FinderContact) feed.f433849a.getCustom(0);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            h0Var.Ba(finderLiveEntranceLogStruct, username);
            String str = feed.f433851c;
            finderLiveEntranceLogStruct.t(str);
            finderLiveEntranceLogStruct.f54295e = 0L;
            finderLiveEntranceLogStruct.u("0");
            finderLiveEntranceLogStruct.f54299i = feed.f433852d.f434604d;
            String str2 = feed.f433853e;
            finderLiveEntranceLogStruct.r(str2);
            finderLiveEntranceLogStruct.f54301k = feed.f433850b;
            finderLiveEntranceLogStruct.f54302l = 0L;
            finderLiveEntranceLogStruct.f54303m = 0L;
            finderLiveEntranceLogStruct.w("");
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            finderLiveEntranceLogStruct.s(fx1.b.c());
            finderLiveEntranceLogStruct.f54306p = -1L;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            finderLiveEntranceLogStruct.q(fx1.b.d());
            if (!wk5.i0.x(str2, "temp_", false, 2, null)) {
                ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                if (fx1.b.q(str)) {
                    finderLiveEntranceLogStruct.v(dVar.c(x8.U(str, -1L), d8.b(finderLiveEntranceLogStruct.f54300j)));
                } else {
                    finderLiveEntranceLogStruct.v(str2);
                }
            } else if (kotlin.jvm.internal.o.b(finderLiveEntranceLogStruct.f54300j, "temp_2")) {
                ((h0) bv4.n0.c(h0.class)).getClass();
                finderLiveEntranceLogStruct.v(h0.f433913i.f433971z);
            } else {
                finderLiveEntranceLogStruct.v(str2);
            }
            finderLiveEntranceLogStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.Audience21053Report", "report21053OnExposure, mixsearch, struct:\nnickName=" + feed.f433855g + "\nuserName=" + finderLiveEntranceLogStruct.f54294d + "\nfeedID=" + finderLiveEntranceLogStruct.f54296f + "\nliveIDStr=" + finderLiveEntranceLogStruct.f54310t + "\nactionTS=" + finderLiveEntranceLogStruct.f54298h + "\naction=" + finderLiveEntranceLogStruct.f54299i + "\ncommentScene=" + finderLiveEntranceLogStruct.f54300j + "\nindex=" + finderLiveEntranceLogStruct.f54301k + "\nenterStatus=" + finderLiveEntranceLogStruct.f54302l + "\nshareType=" + finderLiveEntranceLogStruct.f54303m + "\nshareUserName=" + finderLiveEntranceLogStruct.f54304n + "\ncontextId=" + finderLiveEntranceLogStruct.f54305o + "\nonlineNum=" + finderLiveEntranceLogStruct.f54306p + "\nclickTabContextId=" + finderLiveEntranceLogStruct.f54307q + "\nisPrivate=" + finderLiveEntranceLogStruct.f54308r + "\nsessionBuffer=" + finderLiveEntranceLogStruct.f54309s + "\nsnsFeedId=" + finderLiveEntranceLogStruct.f54311u + "\nsessionID=" + finderLiveEntranceLogStruct.f54297g, null);
        }
    }
}
