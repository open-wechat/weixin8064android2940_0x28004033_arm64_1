package ye4;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b extends h3 implements View.OnClickListener {

    /* renamed from: d */
    public final TextView f435230d;

    /* renamed from: e */
    public final TextView f435231e;

    /* renamed from: f */
    public final WeImageView f435232f;

    /* renamed from: g */
    public final WeImageView f435233g;

    /* renamed from: h */
    public final ImageView f435234h;

    /* renamed from: i */
    public final LinearLayout f435235i;

    /* renamed from: m */
    public final /* synthetic */ c f435236m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, View view, int i16) {
        super(view);
        this.f435236m = cVar;
        view.setOnClickListener(this);
        this.f435230d = (TextView) view.findViewById(R.id.obc);
        this.f435232f = (WeImageView) view.findViewById(R.id.h5n);
        this.f435235i = (LinearLayout) view.findViewById(R.id.m7g);
        this.f435231e = (TextView) view.findViewById(R.id.cu2);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.lhs);
        this.f435233g = weImageView;
        ImageView imageView = (ImageView) view.findViewById(R.id.d0v);
        this.f435234h = imageView;
        if (i16 == 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, 0);
            imageView.setLayoutParams(layoutParams);
            weImageView.setImageResource(R.raw.icons_outlined_arrow);
            weImageView.setIconColor(cVar.f435239f.f435241b.getResources().getColor(R.color.FG_2));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/ui/BankCardListBottomSheetUI$RecycleViewAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AdapterView.OnItemClickListener onItemClickListener = this.f435236m.f435237d;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, view, getPosition(), getPosition());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/ui/BankCardListBottomSheetUI$RecycleViewAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
