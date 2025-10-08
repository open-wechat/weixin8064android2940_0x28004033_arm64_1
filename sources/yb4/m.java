package yb4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class m extends LinearLayout implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public di5.a f433647d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f433648e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f433649f;

    /* renamed from: g, reason: collision with root package name */
    public di5.a f433650g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f433651h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f433652i;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f433653m;

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f433654n;

    /* renamed from: o, reason: collision with root package name */
    public final ViewGroup f433655o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f433656p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f433657q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f433658r;

    public m(Context context) {
        super(context);
        this.f433656p = true;
        this.f433657q = oh5.h.a(new l(this));
        this.f433658r = oh5.h.a(new k(this));
        LayoutInflater.from(context).inflate(R.layout.d0l, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.hip);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f433652i = viewGroup;
        View viewFindViewById2 = findViewById(R.id.him);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = findViewById(R.id.hin);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById3;
        this.f433653m = viewGroup2;
        View viewFindViewById4 = findViewById(R.id.hil);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewFindViewById4;
        this.f433654n = viewGroup3;
        View viewFindViewById5 = findViewById(R.id.hio);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ViewGroup viewGroup4 = (ViewGroup) viewFindViewById5;
        this.f433655o = viewGroup4;
        b(viewGroup, R.raw.icons_filled_time, R.string.k8h);
        b((ViewGroup) viewFindViewById2, R.raw.icons_filled_delete, R.string.k8e);
        b(viewGroup2, R.raw.icons_filled_pencil, R.string.k8f);
        b(viewGroup3, R.raw.icons_filled_caption, R.string.k8d);
        b(viewGroup4, R.raw.icons_filled_talk, R.string.k8g);
    }

    private final Drawable getDownDrawable() {
        return (Drawable) ((oh5.n) this.f433658r).getValue();
    }

    private final Drawable getUpDrawable() {
        return (Drawable) ((oh5.n) this.f433657q).getValue();
    }

    public final void a() {
        setBackground(getDownDrawable());
    }

    public final void b(ViewGroup viewGroup, int i16, int i17) {
        ((TextView) viewGroup.findViewById(R.id.obc)).setText(is4.a.r(getContext(), i17));
        ((WeImageView) viewGroup.findViewById(R.id.h5n)).setImageResource(i16);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.bs7);
        if (imageView != null) {
            imageView.setImageDrawable(is4.a.i(getContext(), R.raw.popvideo_post_selected_origin));
        }
        viewGroup.setOnClickListener(this);
    }

    public final void c() {
        setBackground(getUpDrawable());
    }

    public final di5.a getDeleteListener() {
        return this.f433648e;
    }

    public final di5.a getEditCaptionListener() {
        return this.f433650g;
    }

    public final di5.a getEditContentListener() {
        return this.f433649f;
    }

    public final di5.a getEditTimeListener() {
        return this.f433647d;
    }

    public final di5.a getReadTextListener() {
        return this.f433651h;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        di5.a aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/timeedit/TimeEditMenuView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.him) {
            di5.a aVar2 = this.f433648e;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.hip) {
            di5.a aVar3 = this.f433647d;
            if (aVar3 != null) {
                aVar3.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.hin) {
            di5.a aVar4 = this.f433649f;
            if (aVar4 != null) {
                aVar4.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.hil) {
            di5.a aVar5 = this.f433650g;
            if (aVar5 != null) {
                aVar5.invoke();
            }
        } else if (numValueOf != null && numValueOf.intValue() == R.id.hio && (aVar = this.f433651h) != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/timeedit/TimeEditMenuView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void setDeleteListener(di5.a aVar) {
        this.f433648e = aVar;
    }

    public final void setEditCaptionListener(di5.a aVar) {
        this.f433650g = aVar;
    }

    public final void setEditContentListener(di5.a aVar) {
        this.f433649f = aVar;
    }

    public final void setEditTimeListener(di5.a aVar) {
        this.f433647d = aVar;
    }

    public final void setReadTextListener(di5.a aVar) {
        this.f433651h = aVar;
    }
}
