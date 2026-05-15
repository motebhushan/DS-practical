import PyPDF2
import sys

def extract_text(pdf_path, txt_path):
    with open(pdf_path, 'rb') as f:
        reader = PyPDF2.PdfReader(f)
        text = ''
        for i in range(len(reader.pages)):
            text += reader.pages[i].extract_text() + '\n'
            
    with open(txt_path, 'w', encoding='utf-8') as f:
        f.write(text)

extract_text('LP-V LAB MANNUAL.pdf', 'lab_manual_text.txt')
