package com.librofacil.app.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.librofacil.app.R;
import com.librofacil.app.model.Libro;
import java.util.List;

public class LibroAdapter extends RecyclerView.Adapter<LibroAdapter.LibroViewHolder> {
    private List<Libro> libros;
    private OnLibroClickListener listener;

    public interface OnLibroClickListener {
        void onSolicitarClick(Libro libro);
    }

    public LibroAdapter(List<Libro> libros, OnLibroClickListener listener) {
        this.libros = libros;
        this.listener = listener;
    }

    @NonNull
    @Override
    public LibroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_libro, parent, false);
        return new LibroViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LibroViewHolder holder, int position) {
        Libro libro = libros.get(position);
        holder.tvTitulo.setText(libro.getTitulo());
        holder.tvAutor.setText(libro.getAutor());
        holder.tvEstado.setText(libro.isDisponible() ? "Disponible" : "No disponible");
        holder.tvEstado.setTextColor(libro.isDisponible() ?
                holder.itemView.getContext().getResources().getColor(R.color.green_500) :
                holder.itemView.getContext().getResources().getColor(android.R.color.holo_red_dark));

        holder.btnSolicitar.setEnabled(libro.isDisponible());
        holder.btnSolicitar.setOnClickListener(v -> {
            if (listener != null && libro.isDisponible()) {
                listener.onSolicitarClick(libro);
            }
        });
    }

    @Override
    public int getItemCount() {
        return libros.size();
    }

    public void actualizarLista(List<Libro> nuevaLista) {
        this.libros = nuevaLista;
        notifyDataSetChanged();
    }

    static class LibroViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvAutor, tvEstado;
        Button btnSolicitar;

        public LibroViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvAutor = itemView.findViewById(R.id.tvAutor);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            btnSolicitar = itemView.findViewById(R.id.btnSolicitar);
        }
    }
}