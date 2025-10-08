package ym1;

import bv4.n0;
import com.tencent.tavkit.component.TAVExporter;
import hm0.d;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.List;
import oy1.e;

/* loaded from: classes13.dex */
public final class b extends d {

    /* renamed from: o */
    public Integer f437781o;

    /* renamed from: p */
    public final a f437782p;

    /* renamed from: q */
    public List f437783q;

    /* renamed from: r */
    public int f437784r;

    public b() {
        super(false, 1, null);
        this.f437782p = new a();
        this.f437783q = new ArrayList();
    }

    public final void c() {
        this.f263310c = TAVExporter.VIDEO_EXPORT_WIDTH;
        this.f263309b = (((int) (TAVExporter.VIDEO_EXPORT_WIDTH * (this.f263309b / this.f263310c))) / 16) * 16;
        this.f263311d = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finder_screec_cast_pc_video_bitrate, 4000) * 1000;
        this.f263314g = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finder_screec_cast_pc_video_iframe_interval, 3);
    }

    @Override // hm0.d
    public String toString() {
        return "mVideoWidth:" + this.f263309b + "  mVideoHeight : " + this.f263310c + " mBitRate : " + this.f263311d + " , mFps : " + this.f263312e + ' ';
    }
}
