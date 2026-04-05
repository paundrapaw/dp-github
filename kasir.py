# Program Kasir Sederhana

print("=== PROGRAM KASIR ===")

nama_barang = input("Masukkan nama barang: ")
harga = int(input("Masukkan harga barang: "))
jumlah = int(input("Masukkan jumlah barang: "))

total = harga * jumlah

print("\n=== STRUK BELANJA ===")
print("Nama Barang :", nama_barang)
print("Harga       : Rp", harga)
print("Jumlah      :", jumlah)
print("Total Bayar : Rp", total)
