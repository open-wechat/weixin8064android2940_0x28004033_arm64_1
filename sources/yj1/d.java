package yj1;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.zp3;

/* loaded from: classes3.dex */
public final class d extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f437183d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f437184e;

    /* renamed from: f, reason: collision with root package name */
    public di5.p f437185f;

    public d(Activity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f437183d = context;
        this.f437184e = new ArrayList();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f437184e.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        Object obj = this.f437184e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (zp3) obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        Activity activity = this.f437183d;
        if (view == null) {
            view = View.inflate(activity, R.layout.dyg, null);
            view.setTag(new a());
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.ui.BizFansBlackListAdapter.ContactViewHolder");
        a aVar = (a) tag;
        View viewFindViewById = view.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        aVar.f437165a = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        aVar.f437166b = (TextView) viewFindViewById2;
        Object obj = this.f437184e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        zp3 zp3Var = (zp3) obj;
        if (zp3Var.f416310d.f395001f == 1) {
            vu0.a aVarB = vu0.a.b();
            String str = zp3Var.f416310d.f394999d;
            ImageView imageView = aVar.f437165a;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("avatarIv");
                throw null;
            }
            wu0.f fVar = new wu0.f();
            fVar.f417299t = true;
            aVarB.h(str, imageView, fVar.a());
        } else {
            vu0.a aVarB2 = vu0.a.b();
            String str2 = zp3Var.f416310d.f394999d;
            ImageView imageView2 = aVar.f437165a;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("avatarIv");
                throw null;
            }
            wu0.f fVar2 = new wu0.f();
            fVar2.f417299t = false;
            aVarB2.h(str2, imageView2, fVar2.a());
        }
        TextView textView = aVar.f437166b;
        if (textView == null) {
            kotlin.jvm.internal.o.o("nicknameTv");
            throw null;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String str3 = zp3Var.f416310d.f395000e;
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, str3));
        View viewFindViewById3 = view.findViewById(R.id.ds5);
        viewFindViewById3.setOnLongClickListener(new b(this, viewFindViewById3, i16));
        viewFindViewById3.setOnClickListener(new c(this, viewFindViewById3, i16));
        return view;
    }
}
