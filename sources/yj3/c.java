package yj3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bk3.g;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import di5.p;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.n0;
import pp2.f5;
import pp2.w7;

/* loaded from: classes12.dex */
public final class c extends bk3.d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p pVar, pj3.c clickCallback, boolean z16) {
        super(pVar, clickCallback, z16);
        o.g(clickCallback, "clickCallback");
    }

    @Override // bk3.d, c75.r
    public int e() {
        return R.layout.e_t;
    }

    @Override // bk3.d, c75.r
    /* renamed from: o */
    public void h(s0 holder, g item, int i16, int i17, boolean z16, List list) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        o.g(holder, "holder");
        o.g(item, "item");
        AudioCacheInfo audioCacheInfo = item.f16837d;
        FinderObject finderObject = audioCacheInfo.f146513y;
        if (finderObject == null || (objectDesc = finderObject.getObjectDesc()) == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null) {
            return;
        }
        if (!(list == null || list.isEmpty())) {
            for (Object obj : list) {
                if ((obj instanceof l) && ((l) obj).f319907d == bk3.e.f16832d) {
                    w(holder, item);
                }
            }
            return;
        }
        String coverUrl = finderMedia.getCoverUrl();
        String str = coverUrl == null || coverUrl.length() == 0 ? finderMedia.getThumbUrl() + finderMedia.getThumb_url_token() : finderMedia.getCoverUrl() + finderMedia.getCover_url_token();
        ImageView imageView = (ImageView) holder.n(R.id.thx);
        ((f5) bv4.n0.c(f5.class)).getClass();
        w7.a(b32.l.f11570a, str, imageView, null, null, 12, null);
        ((TextView) holder.n(R.id.thw)).setText(audioCacheInfo.f146508t);
        ((TextView) holder.n(R.id.thv)).setText(finderObject.getRecommendReason());
        w(holder, item);
        View viewN = holder.n(R.id.f42406ti2);
        if (viewN != null) {
            viewN.setOnClickListener(new a(this, holder, item));
        }
        p pVar = this.f16828e;
        if (pVar != null) {
            View itemView = holder.itemView;
            o.f(itemView, "itemView");
            pVar.invoke(itemView, item);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w(c75.s0 r19, bk3.g r20) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yj3.c.w(c75.s0, bk3.g):void");
    }
}
