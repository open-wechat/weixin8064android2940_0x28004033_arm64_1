package ye4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import tw4.g4;
import tw4.h4;

/* loaded from: classes10.dex */
public class c extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public AdapterView.OnItemClickListener f435237d;

    /* renamed from: e, reason: collision with root package name */
    public g4 f435238e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f435239f;

    public c(d dVar) {
        this.f435239f = dVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f435238e.size() + this.f435239f.f435246g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16 < this.f435238e.size() ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        b bVar = (b) h3Var;
        int size = this.f435238e.size();
        d dVar = this.f435239f;
        if (i16 >= size) {
            if (dVar.f435246g.size() <= 0 || i16 >= this.f435238e.size() + dVar.f435246g.size()) {
                return;
            }
            h4 h4Var = (h4) ((ArrayList) dVar.f435246g.f367632d).get(i16 - this.f435238e.size());
            bVar.f435230d.setText(h4Var.getTitle());
            if (dVar.f435252m >= this.f435238e.size() + dVar.f435246g.size()) {
                dVar.f435252m = 0;
            }
            Drawable icon = h4Var.getIcon();
            Context context = dVar.f435241b;
            WeImageView weImageView = bVar.f435232f;
            if (icon != null) {
                weImageView.setVisibility(0);
                weImageView.setImageDrawable(h4Var.getIcon());
                int i17 = h4Var.f367665u;
                if (i17 != 0) {
                    weImageView.setIconColor(i17);
                } else {
                    weImageView.setIconColor(context.getResources().getColor(R.color.a9e));
                }
            } else {
                weImageView.setVisibility(8);
            }
            boolean z16 = h4Var.f367662r;
            LinearLayout linearLayout = bVar.f435235i;
            TextView textView = bVar.f435230d;
            if (z16) {
                textView.setTextColor(context.getResources().getColor(R.color.f35566fj));
                linearLayout.setBackgroundResource(R.color.a9e);
                weImageView.setAlpha(0.1f);
            } else {
                textView.setTextColor(textView.getTextColors());
                linearLayout.setBackgroundResource(R.drawable.and);
            }
            TextView textView2 = bVar.f435231e;
            if (textView2 != null) {
                if (TextUtils.isEmpty(h4Var.f367660p)) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    textView2.setText(h4Var.f367660p);
                }
                textView2.setImportantForAccessibility(2);
            }
            linearLayout.setContentDescription(a3.f181960a.getString(R.string.kdw, textView.getText(), textView2.getText()));
            boolean z17 = h4Var.f367662r;
            WeImageView weImageView2 = bVar.f435233g;
            if (z17) {
                if (weImageView2 != null) {
                    weImageView2.setVisibility(4);
                }
                textView2.setTextColor(context.getResources().getColor(R.color.f35566fj));
                weImageView.setAlpha(0.1f);
            } else {
                textView2.setTextColor(context.getResources().getColor(R.color.f35567fk));
                if (weImageView2 != null) {
                    weImageView2.setVisibility(0);
                }
            }
            ImageView imageView = bVar.f435234h;
            if (imageView != null) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        if (dVar.f435252m >= this.f435238e.size()) {
            dVar.f435252m = 0;
        }
        bVar.f435235i.setFocusable(true);
        h4 h4Var2 = (h4) ((ArrayList) this.f435238e.f367632d).get(i16);
        CharSequence title = h4Var2.getTitle();
        TextView textView3 = bVar.f435230d;
        textView3.setText(title);
        Drawable icon2 = h4Var2.getIcon();
        Context context2 = dVar.f435241b;
        WeImageView weImageView3 = bVar.f435232f;
        if (icon2 != null) {
            weImageView3.setVisibility(0);
            weImageView3.setImageDrawable(h4Var2.getIcon());
            int i18 = h4Var2.f367665u;
            if (i18 != 0) {
                weImageView3.setIconColor(i18);
            } else {
                weImageView3.setIconColor(context2.getResources().getColor(R.color.a9e));
            }
        } else if (dVar.f435251l) {
            weImageView3.setVisibility(4);
        } else {
            weImageView3.setVisibility(8);
        }
        boolean z18 = h4Var2.f367662r;
        LinearLayout linearLayout2 = bVar.f435235i;
        if (z18) {
            textView3.setTextColor(context2.getResources().getColor(R.color.f35566fj));
            weImageView3.setAlpha(77);
            linearLayout2.setBackgroundResource(R.color.a9e);
        } else {
            weImageView3.setAlpha(255);
            textView3.setTextColor(context2.getResources().getColor(R.color.f35565fi));
        }
        TextView textView4 = bVar.f435231e;
        if (textView4 != null) {
            if (TextUtils.isEmpty(h4Var2.f367660p)) {
                textView4.setVisibility(8);
            } else {
                textView4.setVisibility(0);
                textView4.setText(h4Var2.f367660p);
                if (dVar.f435250k) {
                    textView4.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
        }
        linearLayout2.setContentDescription(a3.f181960a.getString(R.string.kdw, textView3.getText(), textView4.getText()));
        boolean z19 = h4Var2.f367662r;
        WeImageView weImageView4 = bVar.f435233g;
        if (z19) {
            if (weImageView4 != null) {
                weImageView4.setVisibility(4);
            }
            textView4.setTextColor(context2.getResources().getColor(R.color.f35566fj));
        } else {
            textView4.setTextColor(context2.getResources().getColor(R.color.f35567fk));
            if (dVar.f435252m == i16) {
                if (weImageView4 != null) {
                    weImageView4.setVisibility(0);
                }
                linearLayout2.setContentDescription(a3.f181960a.getString(R.string.kdx, textView3.getText(), textView4.getText()));
            } else if (weImageView4 != null) {
                weImageView4.setVisibility(4);
            }
        }
        ImageView imageView2 = bVar.f435234h;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (dVar.f435246g.size() == 0 && i16 == this.f435238e.size() - 1 && imageView2 != null) {
            ((LinearLayout.LayoutParams) imageView2.getLayoutParams()).setMargins(0, 0, 0, 0);
        }
        textView4.setImportantForAccessibility(2);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new b(this, LayoutInflater.from(this.f435239f.f435241b).inflate(R.layout.bt9, viewGroup, false), i16);
    }
}
