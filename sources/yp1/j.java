package yp1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ up1.a f438312d;

    /* renamed from: e */
    public final /* synthetic */ q f438313e;

    public j(q qVar, up1.a aVar) {
        this.f438313e = qVar;
        this.f438312d = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RecordConfigProvider recordConfigProviderG = RecordConfigProvider.g(4);
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        ((HashMap) map).put("plugin_filter", Boolean.TRUE);
        ((HashMap) map).put("plugin_poi", true);
        ((HashMap) map).put("plugin_tip", true);
        ((HashMap) map).put("plugin_menu", true);
        recordConfigProviderG.f146463o = uICustomParam;
        q qVar = this.f438313e;
        if (qVar.f438342o) {
            gi3.i.f247264a.d(qVar.f438329b.getContext(), 4100, R.anim.e0, R.anim.e1, recordConfigProviderG, 0);
        } else {
            Intent intent = new Intent();
            qVar.getClass();
            SightParams sightParams = (SightParams) intent.getParcelableExtra("KEY_SIGHT_PARAMS");
            if (sightParams == null) {
                sightParams = new SightParams(4, 0);
            }
            String str = "micromsg_" + System.currentTimeMillis();
            String str2 = vj0.b.m() + str + ".mp4";
            String str3 = vj0.b.m() + str + ".jpeg";
            int intExtra = intent.getIntExtra("key_pick_local_media_duration", 60);
            SightParams sightParams2 = new SightParams(4, 1);
            sightParams2.f140015e = 2;
            sightParams2.f140014d = 0;
            if (sightParams2.f140016f == null) {
                sightParams2.f140016f = new VideoTransPara();
            }
            sightParams2.f140016f.f66757h = intExtra;
            sightParams2.a(str, str2, str3, mt4.c.d() + String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpg"));
            intent.putExtra("KEY_SIGHT_PARAMS", sightParams);
            j70.o oVar = (j70.o) n0.c(j70.o.class);
            Context context = qVar.f438329b.getContext();
            ((i70.e) oVar).getClass();
            g7.i(context, 4101, intent, 4, 1);
        }
        this.f438312d.u0(256L);
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/widget/EditorFooterPanel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
