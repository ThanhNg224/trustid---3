package vn.leeon.trustid.validators

import android.content.Context
import androidx.appcompat.widget.AppCompatEditText
import com.mobsandgeeks.saripaar.QuickRule
import vn.leeon.trustid.R


/**
 * Created by Surface on 15/08/2017.
 */

class DocumentNumberRule : QuickRule<AppCompatEditText>() {

    override fun isValid(editText: AppCompatEditText): Boolean =
        MrzInputFormat.isDocumentNumber(editText.text)

    override fun getMessage(context: Context): String {
        return context.getString(R.string.error_validation_document_number)
    }

}
