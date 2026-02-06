
const API_BASE = 'http://localhost:8080/api/ventas';

async function cargarDatos() {
  try {
    // Cliente top
    const topRes = await fetch(`${API_BASE}/cliente-top`);
    const top = await topRes.json();
    document.getElementById('top-client').innerHTML = `
      <strong>${top.cliente}</strong><br>
      Monto total: $${top.montoTotal.toLocaleString('es-CL')}<br>
      Compras: ${top.cantidadCompras}
    `;

    // Regiones
    const regionsRes = await fetch(`${API_BASE}/por-region`);
    const regions = await regionsRes.json();
    
    const tbody = document.querySelector('#regions-table tbody');
    tbody.innerHTML = '';
    regions.forEach(r => {
      const tr = document.createElement('tr');
      tr.innerHTML = `
        <td>${r.region}</td>
        <td>$${r.totalVentas.toLocaleString('es-CL')}</td>
        <td>${r.cantidadVentas}</td>
      `;
      tbody.appendChild(tr);
    });

    // Gráfico simple de barras
    const ctx = document.getElementById('regionsChart').getContext('2d');
    new Chart(ctx, {
      type: 'bar',
      data: {
        labels: regions.map(r => r.region),
        datasets: [{
          label: 'Total Ventas',
          data: regions.map(r => r.totalVentas),
          backgroundColor: 'rgba(0, 123, 255, 0.6)',
          borderColor: 'rgba(0, 123, 255, 1)',
          borderWidth: 1
        }]
      },
      options: { scales: { y: { beginAtZero: true } } }
    });

  } catch (err) {
    console.error(err);
    document.getElementById('top-client').textContent = 'Error al cargar datos';
  }
}

async function filtrarVentas() {
  const inicio = document.getElementById('fechaInicio').value;
  const fin = document.getElementById('fechaFin').value;

  if (!inicio || !fin) {
    alert('Selecciona ambas fechas');
    return;
  }

  try {
    const res = await fetch(`${API_BASE}/filtrar?fechaInicio=${inicio}&fechaFin=${fin}`);
    const ventas = await res.json();

    const tbody = document.querySelector('#ventas-filtradas tbody');
    tbody.innerHTML = '';
    ventas.forEach(v => {
      const tr = document.createElement('tr');
      tr.innerHTML = `
        <td>${v.cliente}</td>
        <td>$${v.monto.toLocaleString('es-CL')}</td>
        <td>${v.fecha}</td>
        <td>${v.region}</td>
      `;
      tbody.appendChild(tr);
    });

  } catch (err) {
    console.error(err);
    alert('Error al filtrar ventas');
  }
}

// Carga inicial
window.onload = cargarDatos;