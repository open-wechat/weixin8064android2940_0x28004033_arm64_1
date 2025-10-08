package zl3;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.w0;
import c75.y0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class l implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f446179a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f446180b;

    public l(m mVar, AppCompatActivity appCompatActivity) {
        this.f446179a = mVar;
        this.f446180b = appCompatActivity;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        m2.j(d05.o.TAG, "onScrollStatsChanged", null);
        LinkedList linkedList = data.f20470i;
        if (!linkedList.isEmpty()) {
            kotlinx.coroutines.l.d(this.f446179a.getLifecycleScope(), null, null, new k(linkedList, this.f446180b, null), 3, null);
        }
    }
}
