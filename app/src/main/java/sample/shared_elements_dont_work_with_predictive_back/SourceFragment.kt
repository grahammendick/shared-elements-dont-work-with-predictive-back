package sample.shared_elements_dont_work_with_predictive_back

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.fragment.app.replace
import androidx.transition.Fade

class SourceFragment : Fragment(R.layout.fragment_source) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        exitTransition = Fade()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val logoView: View = view.findViewById(R.id.android_logo)
        logoView.setOnClickListener {
            parentFragmentManager.commit {
                setReorderingAllowed(true)
                addSharedElement(logoView, logoView.transitionName)
                replace<DestinationFragment>(R.id.content)
                addToBackStack(null)
            }
        }
    }
}
