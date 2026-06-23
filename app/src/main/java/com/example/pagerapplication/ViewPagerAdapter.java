package com.example.pagerapplication;

import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * PagerにViewを表示するためのAdapter
 */
public class ViewPagerAdapter extends PagerAdapter {
    // Pagerに表示するViewのリスト
    private final List<View> mViews = new ArrayList<>();

    /**
     * Pagerに表示するアイテムの数
     * @return アイテム数
     */
    @Override
    public int getCount() {
        return mViews.size();
    }

    @Override
    public int getItemPosition(@NonNull Object object) {
        return POSITION_NONE;
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
        return Objects.equals(view, object);
    }

    /**
     * アイテム追加
     * @param container ViewPager
     * @param position ページの位置
     * @return positionの位置のView
     */
    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        View view = mViews.get(position);
        Objects.requireNonNull(view);
        container.addView(view);
        return view;
    }

    /**
     * アイテム削除
     * @param container ViewPager
     * @param position ページの位置
     * @param object ページのView
     * {@link #instantiateItem(ViewGroup, int)}.
     */
    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        if (position >= mViews.size()) {
            return;
        }

        View view = (View) object;
        container.removeView(view);
    }

    /**
     * ページ追加
     * @param position 追加する位置
     * @param view 追加するページ
     * {@link #add(View)}
     */
    public void add(int position, View view) {
        mViews.add(position, view);
        notifyDataSetChanged();
    }

    /**
     * ページ追加
     * @param view 追加するページ
     * {@link #add(int, View)}
     */
    public void add(View view) {
        mViews.add(view);
        notifyDataSetChanged();
    }

    /**
     * ページ削除
     * @param view 削除するページ
     * {@link #remove(int)}
     */
    public void remove(View view) {
        mViews.remove(view);
        notifyDataSetChanged();
    }

    /**
     * ページ削除
     * @param position 削除するページの位置
     * {@link #remove(View)}
     */
    public void remove(int position) {
        mViews.remove(position);
        notifyDataSetChanged();
    }

    /**
     * ページクリア
     */
    public void clear() {
        mViews.clear();
        notifyDataSetChanged();
    }
}
