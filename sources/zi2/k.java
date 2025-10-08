package zi2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gb0.z0;
import hb0.m0;
import mu0.r;
import oh5.f0;

/* loaded from: classes12.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f445026d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(0);
        this.f445026d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = l.X;
        ((z0) ((m0) n0.c(m0.class))).getClass();
        l.Y = r.ga(4);
        StringBuilder sb6 = new StringBuilder("[updatePreloadInfo]\nisSupportH265=");
        sb6.append(l.Y);
        sb6.append("\nisSupportH266=");
        l lVar = this.f445026d;
        sb6.append(lVar.f445047t);
        sb6.append("\n[prev:next]Count=");
        sb6.append(lVar.f445029b);
        sb6.append(':');
        sb6.append(lVar.f445030c);
        sb6.append("\nmaxPreloadPercent=");
        sb6.append(lVar.f445031d);
        sb6.append("\nmaxPreloadBitRate=");
        sb6.append(lVar.f445038k);
        sb6.append(", maxPreloadBytes=");
        sb6.append(x8.e0(lVar.f445032e));
        sb6.append("\nmaxPreloadTaskCount=");
        sb6.append(lVar.f445033f);
        sb6.append("\n[preload:play]ConcurrentCount=");
        sb6.append(lVar.f445034g);
        sb6.append(':');
        sb6.append(lVar.f445035h);
        sb6.append("\n[startPreloadSecs:startPreloadPercent]=");
        sb6.append(lVar.f445037j);
        sb6.append(':');
        sb6.append(lVar.f445036i);
        sb6.append("\nisOpenMultiBitRateDownload=");
        sb6.append(lVar.f445046s);
        sb6.append("\nhotFeed=");
        sb6.append(lVar.f445043p.size());
        sb6.append("\nmegaVideo[prev:next]Count=");
        sb6.append(lVar.f445041n);
        sb6.append(':');
        sb6.append(lVar.f445042o);
        sb6.append("\nmegaVideoMaxBitrate=");
        sb6.append(lVar.f445040m);
        sb6.append("\nhotMegaVideoMediaSet=");
        sb6.append(lVar.f445044q.size());
        sb6.append("\nminBufferLength=");
        sb6.append(lVar.f445052y);
        sb6.append("\nmaxBufferLength=");
        sb6.append(lVar.f445053z);
        sb6.append("\nminCurrentFeedBufferLength=");
        sb6.append(lVar.A);
        sb6.append("\ncanPreCreatedPlayer=");
        sb6.append(lVar.B);
        sb6.append("\nlsBufferSize=");
        sb6.append(lVar.F);
        sb6.append("\nlsSendSocketBufferSize=");
        sb6.append(lVar.G);
        sb6.append("\ntcpRecvBufferSize=");
        sb6.append(lVar.H);
        sb6.append("\nlast_feed_info_count=");
        sb6.append(lVar.K);
        sb6.append("\nnext_feed_info_count=");
        sb6.append(lVar.L);
        sb6.append("\nflow_view_preload=");
        sb6.append(lVar.N);
        sb6.append('\n');
        m2.j("Finder.MediaPreloadModel", sb6.toString(), null);
        return f0.f319900a;
    }
}
