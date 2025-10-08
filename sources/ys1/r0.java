package ys1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class r0 extends c2 {

    /* renamed from: e, reason: collision with root package name */
    public final Context f439188e;

    /* renamed from: n, reason: collision with root package name */
    public m0 f439194n;

    /* renamed from: d, reason: collision with root package name */
    public final vu2.e f439187d = new vu2.e();

    /* renamed from: f, reason: collision with root package name */
    public final boolean f439189f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f439190g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f439191h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f439192i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f439193m = true;

    public r0(Context context) {
        this.f439188e = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f439187d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((com.tencent.mm.plugin.downloader_app.model.q0) this.f439187d.get(i16)).f91942c;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00f1  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r27, int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys1.r0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        Context context = this.f439188e;
        View view = new View(context);
        switch (i16) {
            case 1:
            case 3:
            case 5:
                view = LayoutInflater.from(context).inflate(R.layout.a4m, viewGroup, false);
                break;
            case 2:
            case 4:
            case 6:
                view = LayoutInflater.from(context).inflate(R.layout.a4o, viewGroup, false);
                break;
            case 7:
                view = LayoutInflater.from(context).inflate(R.layout.a4l, viewGroup, false);
                break;
            case 8:
                view = LayoutInflater.from(context).inflate(R.layout.a4j, viewGroup, false);
                break;
        }
        return new q0(view);
    }

    public void v(LinkedList linkedList) {
        if (x8.L0(linkedList)) {
            return;
        }
        int size = linkedList.size();
        vu2.e eVar = this.f439187d;
        if (size != 1) {
            eVar.removeAll(linkedList);
            com.tencent.mm.ipcinvoker.w0.c(true, new p0(this));
        } else {
            int iIndexOf = eVar.indexOf(linkedList.get(0));
            eVar.remove(iIndexOf);
            com.tencent.mm.ipcinvoker.w0.c(true, new o0(this, iIndexOf));
        }
    }
}
