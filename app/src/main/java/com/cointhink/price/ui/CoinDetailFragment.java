package com.cointhink.price.ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.cointhink.price.Coin;
import com.cointhink.price.CoinAdapter;
import com.cointhink.price.Constants;
import com.cointhink.price.IconCallback;
import com.cointhink.price.IconMgr;
import com.cointhink.price.R;

public class CoinDetailFragment extends Fragment implements IconCallback {
    private IconMgr iconMgr;
    private ImageView iconView;
    private TextView vol24;
    private TextView chg24;
    private TextView price;
    private TextView name;
    private TextView symbol;
    public Coin coin;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        Log.d(Constants.APP_TAG, "CoinDetail.onCreateView container " + container);
        iconMgr = new IconMgr(this.getContext(), this);

        View view = inflater.inflate(R.layout.detail_activity, container,
                false);

        iconView = (ImageView) view.findViewById(R.id.detail_coinIcon);
        symbol = ((TextView) view.findViewById(R.id.detail_coinSymbol));
        name = ((TextView) view.findViewById(R.id.detail_coinName));
        price = ((TextView) view.findViewById(R.id.detail_coinPrice));
        chg24 = ((TextView) view.findViewById(R.id.detail_coinChange));
        vol24 = ((TextView) view.findViewById(R.id.detail_coinVolume));

        if (coin != null) {
            uiFreshen(coin);
        }
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.d(Constants.APP_TAG, "CoinDetail.onResume");
    }

    public void uiFreshen(Coin coin) {
        Bitmap icon = iconMgr.loadOrFetch(coin, coin.img_url);
        if (icon == null) {
            iconView.setImageResource(R.drawable.icon_blank);
        } else {
            iconView.setImageBitmap(icon);
        }
        symbol.setText(coin.symbol);
        name.setText(coin.name);
        price.setText(CoinAdapter.priceMangle(coin.price));
        chg24.setText(coin.chg_24h);
        chg24.setTextColor(
                CoinAdapter.floatToColor(Float.parseFloat(coin.chg_24h)));
        vol24.setText(CoinAdapter.capParse(coin.vol_24h));
        vol24.setTextColor(
                CoinAdapter.floatToColor(Float.parseFloat(coin.vol_24h)));
    }

    @Override
    public void iconReady(Coin coin, Bitmap bitmap) {

    }
}
