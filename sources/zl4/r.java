package zl4;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f446228a;

    /* renamed from: b, reason: collision with root package name */
    public final View f446229b;

    /* renamed from: c, reason: collision with root package name */
    public final View f446230c;

    /* renamed from: d, reason: collision with root package name */
    public final View f446231d;

    /* renamed from: e, reason: collision with root package name */
    public final View f446232e;

    /* renamed from: f, reason: collision with root package name */
    public WXRTEditText f446233f;

    /* renamed from: g, reason: collision with root package name */
    public WXRTEditText f446234g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f446235h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f446236i;

    public r(t tVar, ImageView subItemImg, View subItemView) {
        kotlin.jvm.internal.o.g(subItemImg, "subItemImg");
        kotlin.jvm.internal.o.g(subItemView, "subItemView");
        this.f446236i = tVar;
        this.f446228a = subItemImg;
        this.f446229b = subItemView;
        this.f446230c = subItemView.findViewById(R.id.nqg);
        this.f446231d = subItemView.findViewById(R.id.nqh);
        this.f446232e = subItemView.findViewById(R.id.nqj);
    }

    public final WXRTEditText a() {
        WXRTEditText wXRTEditText = this.f446234g;
        if (wXRTEditText != null) {
            return wXRTEditText;
        }
        kotlin.jvm.internal.o.o("btnNext");
        throw null;
    }

    public final void b(boolean z16) {
        int i16 = z16 ? 0 : 8;
        View view = this.f446231d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder", "showMask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteMediaGroupItemHolder$SubItemHolder", "showMask", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
