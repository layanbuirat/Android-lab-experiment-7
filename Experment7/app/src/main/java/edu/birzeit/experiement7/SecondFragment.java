package edu.birzeit.experiement7;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class SecondFragment extends Fragment {

    interface communicator {
        void respond(String data);
    }

    private TextView textView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_second, container, false);
        textView = view.findViewById(R.id.textView);
        // Set initial text
        textView.setText("This is the text in the second Fragment");
        return view;
    }

    public void changeData(String data) {
        textView.setText(data);
    }
}