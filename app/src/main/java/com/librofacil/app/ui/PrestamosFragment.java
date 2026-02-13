package com.librofacil.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.librofacil.app.adapter.LibroAdapter;
import com.librofacil.app.databinding.FragmentPrestamosBinding;
import com.librofacil.app.model.Libro;
import java.util.ArrayList;
import java.util.List;

public class PrestamosFragment extends Fragment {
    private FragmentPrestamosBinding binding;
    private LibroAdapter adapter;
    private List<Libro> prestamosActivos;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPrestamosBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        prestamosActivos = new ArrayList<>();
        prestamosActivos.add(new Libro("El problema de los 3 cuerpos", "Cixin Liu", "Infantil", false, ""));
        prestamosActivos.add(new Libro("La guerra de los mundos", "H.G. Wells", "Ciencia", false, ""));

        if (prestamosActivos.isEmpty()) {
            binding.tvVacio.setVisibility(View.VISIBLE);
            binding.recyclerViewPrestamos.setVisibility(View.GONE);
        } else {
            binding.tvVacio.setVisibility(View.GONE);
            binding.recyclerViewPrestamos.setVisibility(View.VISIBLE);

            adapter = new LibroAdapter(prestamosActivos, libro -> {
                libro.setDisponible(true);
                adapter.actualizarLista(prestamosActivos);
            });

            binding.recyclerViewPrestamos.setLayoutManager(new LinearLayoutManager(requireContext()));
            binding.recyclerViewPrestamos.setAdapter(adapter);
        }

        binding.tabLayout.addOnTabSelectedListener(new com.google.android.material.tabs.TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(com.google.android.material.tabs.TabLayout.Tab tab) {
                // Cambiar entre activos/historial (lógica simplificada)
            }
            @Override public void onTabUnselected(com.google.android.material.tabs.TabLayout.Tab tab) {}
            @Override public void onTabReselected(com.google.android.material.tabs.TabLayout.Tab tab) {}
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}