# apacut-ai-tools-manager
<!DOCTYPE html>
<html lang="id">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>APACUT AI TOOLS MANAGER</title>
<style>
*{box-sizing:border-box}
body{
 margin:0;
 font-family:Arial,sans-serif;
 background:#101827;
 color:white;
}
header{
 background:#17243a;
 padding:25px 15px;
 text-align:center;
 border-bottom:2px solid #00d5ff;
}
h1{font-size:23px;color:#00d5ff}
main{padding:18px;max-width:600px;margin:auto}
.card{
 background:#1c2b42;
 padding:20px;
 border-radius:15px;
 margin-bottom:15px;
}
button{
 width:100%;
 padding:14px;
 border:0;
 border-radius:10px;
 background:#00bce5;
 color:#071421;
 font-weight:bold;
 font-size:15px;
}
input{
 width:100%;
 padding:13px;
 border-radius:8px;
 border:1px solid #52647b;
 background:#101827;
 color:white;
 margin:8px 0 15px;
}
small{color:#b8c9d9}
footer{text-align:center;padding:25px;color:#91a4bb}
</style>
</head>
<body>

<header>
<h1>APACUT AI TOOLS MANAGER</h1>
<p>Creator AI • Acut Maidi</p>
</header>

<main>
<div class="card">
<h2>Selamat Datang!</h2>
<p>Kelola semua kebutuhan AI Creator dalam satu tempat.</p>
</div>

<div class="card">
<h3>👤 Akun Pengguna</h3>
<input type="text" id="nama" placeholder="Masukkan nama pengguna">
<button onclick="masuk()">MASUK</button>
<p id="hasil"></p>
</div>

<div class="card">
<h3>🎬 AI Video Tools</h3>
<p>Buat prompt video produk, iklan dan konten kreator.</p>
<button onclick="alert('Fitur sedang dikembangkan')">BUKA AI VIDEO</button>
</div>

<div class="card">
<h3>🖼️ AI Image Tools</h3>
<p>Persiapan fitur gambar AI.</p>
<button onclick="alert('Fitur sedang dikembangkan')">BUKA AI IMAGE</button>
</div>

<div class="card">
<h3>🛍️ Affiliate Tools</h3>
<p>Persiapan fitur promosi produk affiliate.</p>
<button onclick="alert('Fitur sedang dikembangkan')">BUKA AFFILIATE</button>
</div>
</main>

<footer>
© 2026 APACUT MAIDI AI TOOLS
</footer>

<script>
function masuk(){
 let nama=document.getElementById("nama").value.trim();
 if(!nama){
  alert("Masukkan nama terlebih dahulu");
  return;
 }
 document.getElementById("hasil").innerText=
 "Selamat datang, "+nama+"!";
}
</script>

</body>
</html>
