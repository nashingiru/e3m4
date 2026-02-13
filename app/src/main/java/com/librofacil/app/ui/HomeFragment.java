package com.librofacil.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.librofacil.app.adapter.LibroAdapter;
import com.librofacil.app.databinding.FragmentHomeBinding;
import com.librofacil.app.model.Libro;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private FragmentHomeBinding binding;
    private LibroAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        List<Libro> librosDestacados = new ArrayList<>();
        librosDestacados.add(new Libro("El problema de los 3 cuerpos", "Cixin Liu", "Novela", true, ""));
        librosDestacados.add(new Libro("El zoo de papel", "Ken Liu", "Infantil", true, ""));
        librosDestacados.add(new Libro("La guerra de los mundos", "H.G. Wells", "Ciencia", true, ""));

        adapter = new LibroAdapter(librosDestacados, libro -> {
            // Lógica para solicitar préstamo desde home
        });

        binding.recyclerViewDestacados.setLayoutManager(
                new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        );
        binding.recyclerViewDestacados.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}