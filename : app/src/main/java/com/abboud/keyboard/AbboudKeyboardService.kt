package com.abboud.keyboard

import android.graphics.Color
import android.inputmethodservice.InputMethodService
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class AbboudKeyboardService : InputMethodService() {

    private val decorations = listOf(
        "عبود الدرعاوي",
        "꧁ عبود الدرعاوي ꧂",
        "★ عبود الدرعاوي ★",
        "༺ عبود الدرعاوي ༻",
        "❖ عبود الدرعاوي ❖",
        "✦ عبود الدرعاوي ✦"
    )

    private val quotes = listOf(
        "يا ونة المسجون والليل طوّل",
        "على درب الوفا باقين رغم البُعد",
        "عزة النفس فوق كل كلام",
        "توقيع: عبود الدرعاوي"
    )

    private val emojis = listOf("🖤", "🔥", "👑", "✨", "🌹", "💔", "⚡", "🕊️")

    private val arabicRows = listOf(
        listOf("ض", "ص", "ث", "ق", "ف", "غ", "ع", "ه", "خ", "ح", "ج", "د"),
        listOf("ش", "س", "ي", "ب", "ل", "ا", "ت", "ن", "م", "ك", "ط"),
        listOf("ئ", "ء", "ؤ", "ر", "لا", "ى", "ة", "و", "ز", "ظ", "ذ")
    )

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#111318"))
            setPadding(8, 8, 8, 12)
        }

        val header = TextView(this).apply {
            text = "كيبورد عبود الدرعاوي • زخارف وعبارات"
            setTextColor(Color.parseColor("#F5C542"))
            textSize = 13f
            gravity = Gravity.CENTER
            setPadding(4, 4, 4, 8)
        }
        root.addView(header)

        val quickScroll = HorizontalScrollView(this)
        val quickBar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }

        decorations.forEach { deco ->
            quickBar.addView(makeChipButton(deco) {
                currentInputConnection?.commitText("$deco ", 1)
            })
        }
        quotes.forEach { quote ->
            quickBar.addView(makeChipButton(quote) {
                currentInputConnection?.commitText("$quote ", 1)
            })
        }
        quickScroll.addView(quickBar)
        root.addView(quickScroll)

        val emojiScroll = HorizontalScrollView(this)
        val emojiBar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        emojis.forEach { em ->
            emojiBar.addView(makeChipButton(em) {
                currentInputConnection?.commitText(em, 1)
            })
        }
        emojiScroll.addView(emojiBar)
        root.addView(emojiScroll)

        val keysContainer = ScrollView(this)
        val keysLayout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }

        arabicRows.forEach { row ->
            val rowLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }
            row.forEach { ch ->
                rowLayout.addView(makeKeyButton(ch) {
                    currentInputConnection?.commitText(ch, 1)
                })
            }
            keysLayout.addView(rowLayout)
        }

        val bottomRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        bottomRow.addView(makeActionButton("توقيع", "#2B2412") {
            currentInputConnection?.commitText(" — عبود الدرعاوي", 1)
        })
        bottomRow.addView(makeActionButton("مسافة", "#1F2430") {
            currentInputConnection?.commitText(" ", 1)
        })
        bottomRow.addView(makeActionButton("حذف", "#3A1C22") {
            currentInputConnection?.deleteSurroundingText(1, 0)
        })
        bottomRow.addView(makeActionButton("إدخال", "#1D4ED8") {
            val ic = currentInputConnection ?: return@makeActionButton
            val action = currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
            if (action == EditorInfo.IME_ACTION_NONE || action == 0) {
                ic.commitText("\n", 1)
            } else {
                ic.performEditorAction(action ?: EditorInfo.IME_ACTION_DONE)
            }
        })
        keysLayout.addView(bottomRow)

        keysContainer.addView(keysLayout)
        root.addView(keysContainer)

        return root
    }

    private fun makeChipButton(label: String, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 12f
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#232938"))
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(4, 4, 4, 4) }
            layoutParams = params
            setOnClickListener { onClick() }
        }
    }

    private fun makeKeyButton(label: String, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 16f
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#1B202C"))
            val params = LinearLayout.LayoutParams(0, 120, 1f).apply {
                setMargins(3, 4, 3, 4)
            }
            layoutParams = params
            setOnClickListener { onClick() }
        }
    }

    private fun makeActionButton(label: String, bgHex: String, onClick: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 14f
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor(bgHex))
            val params = LinearLayout.LayoutParams(0, 120, 1f).apply {
                setMargins(4, 6, 4, 4)
            }
            layoutParams = params
            setOnClickListener { onClick() }
        }
    }
}
