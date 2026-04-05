# Program Kalkulator Sederhana

while True:
    print("=== KALKULATOR SEDERHANA ===")
    print("1. Penjumlahan")
    print("2. Pengurangan")
    print("3. Perkalian")
    print("4. Pembagian")
    print("5. Keluar")

    pilihan = input("Pilih operasi (1-5): ")

    if pilihan == "5":
        print("Program selesai. Terima kasih!")
        break

    angka1 = float(input("Masukkan angka pertama: "))
    angka2 = float(input("Masukkan angka kedua: "))

    if pilihan == "1":
        hasil = angka1 + angka2
        print("Hasil Penjumlahan =", hasil)

    elif pilihan == "2":
        hasil = angka1 - angka2
        print("Hasil Pengurangan =", hasil)

    elif pilihan == "3":
        hasil = angka1 * angka2
        print("Hasil Perkalian =", hasil)

    elif pilihan == "4":
        if angka2 != 0:
            hasil = angka1 / angka2
            print("Hasil Pembagian =", hasil)
        else:
            print("Error: Tidak bisa dibagi dengan nol!")

    else:
        print("Pilihan tidak valid!")

    print()  # baris kosong