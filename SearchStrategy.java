package com.mycompany.searchingdatagame;

import java.util.ArrayList;
import java.util.List;

public interface SearchStrategy {
    List<String[]> prepare(List<String[]> data);
    int[] search(List<String[]> data, String target);

    // mencari semua nama yang diawali kata kunci.
    int[] searchPrefix(List<String[]> data, String keyword);

    // membandingkan hanya bagian awal nama, sepanjang kata kunci
    static int comparePrefix(String name, String keyword) {
        int length = Math.min(name.length(), keyword.length());
        return name.substring(0, length).compareToIgnoreCase(keyword);
    }
}

class LinearSearch implements SearchStrategy {
    @Override
    public List<String[]> prepare(List<String[]> data) {
        return data; // tidak perlu diurutkan
    }

    @Override
    public int[] search(List<String[]> data, String target) {
        int count = 0;
        for (int i = 0; i < data.size(); i++) {
            count++;
            if (data.get(i)[0].compareToIgnoreCase(target) == 0) {
                return new int[]{i, count};
            }
        }
        return new int[]{-1, count};
    }

    @Override
    public int[] searchPrefix(List<String[]> data, String keyword) {
        int[] found = new int[data.size() + 1];
        int count = 0;
        int total = 0;
        // data tidak terurut, jadi harus diperiksa sampai akhir
        for (int i = 0; i < data.size(); i++) {
            count++;
            if (SearchStrategy.comparePrefix(data.get(i)[0], keyword) == 0) {
                total++;
                found[total] = i;
            }
        }
        found[0] = count;
        return java.util.Arrays.copyOf(found, total + 1);
    }
}

class BinarySearch implements SearchStrategy {
    private int count;

    @Override
    public List<String[]> prepare(List<String[]> data) {
        List<String[]> sorted = new ArrayList<>(data);
        sorted.sort((a, b) -> a[0].compareToIgnoreCase(b[0]));
        return sorted;
    }

    @Override
    public int[] search(List<String[]> data, String target) {
        count = 0;
        int i = lowerBound(data, target, 0, data.size());
        if (i < data.size()) {
            count++;
            if (data.get(i)[0].compareToIgnoreCase(target) == 0) {
                return new int[]{i, count};
            }
        }
        return new int[]{-1, count};
    }

    @Override
    public int[] searchPrefix(List<String[]> data, String keyword) {
        count = 0;
        int first = prefixBound(data, keyword, 0, data.size(), false);
        int end = prefixBound(data, keyword, first, data.size(), true);

        // data sudah terurut, jadi semua yang cocok berderet dari first sampai end
        int[] found = new int[end - first + 1];
        found[0] = count;
        for (int i = first; i < end; i++) {
            found[i - first + 1] = i;
        }
        return found;
    }
    
    private int prefixBound(List<String[]> data, String keyword,
            int low, int high, boolean skipMatches) {
        if (low >= high) {
            return low;
        }
        int mid = (low + high) / 2;
        count++;
        int result = SearchStrategy.comparePrefix(data.get(mid)[0], keyword);
        if (result < 0 || (skipMatches && result == 0)) {
            return prefixBound(data, keyword, mid + 1, high, skipMatches);
        }
        return prefixBound(data, keyword, low, mid, skipMatches);
    }

    // Rekursif: cari posisi PERTAMA yang namanya >= target
    private int lowerBound(List<String[]> data, String target, int low, int high) {
        if (low >= high) {
            return low;
        }
        int mid = (low + high) / 2;
        count++;
        if (data.get(mid)[0].compareToIgnoreCase(target) < 0) {
            return lowerBound(data, target, mid + 1, high);
        }
        return lowerBound(data, target, low, mid);
    }
}