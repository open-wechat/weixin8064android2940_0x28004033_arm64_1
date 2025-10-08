package ze2;

import androidx.appcompat.widget.AppCompatSeekBar;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import dl2.w;
import ph5.n0;
import wq4.kg2;
import wq4.q04;

/* loaded from: classes2.dex */
public final class o {
    public o(kotlin.jvm.internal.i iVar) {
    }

    public final void a(s0 holder, BaseFinderFeed item, boolean z16) {
        String strM;
        AppCompatSeekBar appCompatSeekBar;
        boolean z17;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        q04 q04Var = (q04) n0.X(FeedData.Companion.a(item).getMediaList());
        if (q04Var != null) {
            strM = ej2.h.f221756a.c(item.getItemId(), q04Var, false).m();
            float integer = w.c(w.f214876a, strM, false, false, false, 14, null).field_playProgress;
            if (integer <= 0.0f) {
                kg2 playhistory_info = item.getFeedObject().getFeedObject().getPlayhistory_info();
                int integer2 = playhistory_info != null ? playhistory_info.getInteger(0) : 0;
                integer = (integer2 <= 0 || q04Var.getInteger(3) <= 0) ? 0.0f : (integer2 * 1.0f) / q04Var.getInteger(3);
            }
            AppCompatSeekBar appCompatSeekBar2 = (AppCompatSeekBar) holder.n(R.id.oy0);
            if (appCompatSeekBar2 != null) {
                appCompatSeekBar2.setProgress(fi5.d.b(1000 * integer));
                appCompatSeekBar2.setVisibility(integer > 0.0f ? 0 : 8);
            }
        } else {
            if (z16 && (appCompatSeekBar = (AppCompatSeekBar) holder.n(R.id.oy0)) != null) {
                appCompatSeekBar.setProgress(0);
                appCompatSeekBar.setVisibility(8);
            }
            strM = "";
        }
        String str = strM;
        boolean z18 = true;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z17 = true;
        } else {
            String str2 = z.f182616a;
            z17 = false;
        }
        if (!z17 && !vs4.c.a()) {
            String str3 = z.f182616a;
            z18 = false;
        }
        if (z18) {
            StringBuilder sb6 = new StringBuilder("setPlayProgress force=");
            sb6.append(z16);
            sb6.append(", cachePlayProgress=");
            sb6.append(w.c(w.f214876a, str, false, false, false, 14, null).field_playProgress);
            sb6.append(",breakPointTimeMs=");
            kg2 playhistory_info2 = item.getFeedObject().getFeedObject().getPlayhistory_info();
            sb6.append(playhistory_info2 != null ? Integer.valueOf(playhistory_info2.getInteger(0)) : null);
            sb6.append(",videoDuration=");
            sb6.append(q04Var != null ? Integer.valueOf(q04Var.getInteger(3)) : null);
            m2.j("Finder.MegaVideo.SeeLaterCardConvert", sb6.toString(), null);
        }
    }
}
