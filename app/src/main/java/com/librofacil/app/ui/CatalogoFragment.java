package com.librofacil.app.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.librofacil.app.adapter.LibroAdapter;
import com.librofacil.app.databinding.FragmentCatalogoBinding;
import com.librofacil.app.model.Libro;
import java.util.ArrayList;
import java.util.List;

public class CatalogoFragment extends Fragment implements LibroAdapter.OnLibroClickListener {
    private FragmentCatalogoBinding binding;
    private LibroAdapter adapter;
    private List<Libro> listaLibros;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCatalogoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        listaLibros = new ArrayList<>();
        listaLibros.add(new Libro("El zoo de papel", "Ken Liu", "Infantil", true, ""));
        listaLibros.add(new Libro("El problema de los 3 cuerpos", "Cixin Liu", "Novela", true, ""));
        listaLibros.add(new Libro("La guerra de los mundos", "H.G. Wells", "Ciencia", true, ""));
        listaLibros.add(new Libro("Black Water Sister", "Zen Cho", "Novela", false, ""));
        listaLibros.add(new Libro("Babel", "Rebecca Kuang", "Novela", true, ""));
        listaLibros.add(new Libro("No-Cosas", "Byung-Chul Han", "Filosofía", true, ""));

        adapter = new LibroAdapter(listaLibros, this);

        binding.recyclerViewLibros.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.recyclerViewLibros.setAdapter(adapter);
    }

    @Override
    public void onSolicitarClick(Libro libro) {
        libro.setDisponible(false);
        adapter.actualizarLista(listaLibros);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}