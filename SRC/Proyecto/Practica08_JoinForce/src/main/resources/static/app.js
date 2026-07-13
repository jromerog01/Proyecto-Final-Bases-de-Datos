// Base de API (sirviendo desde el mismo host => sin CORS)
const BASE = "/postgresApp";

/* ------------- helpers UI ------------- */
function $(sel){return document.querySelector(sel)}
function el(id){return document.getElementById(id)}
function showAlert(node, msg, type="ok"){
    node.textContent = msg; node.hidden = false; node.className = `alert ${type}`;
    if(type === "ok") setTimeout(()=>node.hidden = true, 3000);
}
function showRaw(node, toggle, data){
    if(toggle.checked){ node.hidden = false; node.textContent = JSON.stringify(data,null,2); }
    else{ node.hidden = true; node.textContent = ""; }
}
function toArray(x){ return Array.isArray(x) ? x : (x ? [x] : []); }
function notEmpty(v){ return v !== undefined && v !== null && String(v).trim() !== ""; }
function toNullIfBlank(v){ return notEmpty(v) ? v : null; }
function todayStr(){ return new Date().toISOString().slice(0,10); }

/* ------------- pestañas ------------- */
const tabs = document.querySelectorAll(".tab");
tabs.forEach(btn=>{
    btn.addEventListener("click", ()=>{
        tabs.forEach(b=>b.classList.remove("active"));
        btn.classList.add("active");
        const tab = btn.dataset.tab;
        document.querySelectorAll(".tabpanel").forEach(p => p.classList.remove("active"));
        el(`tab-${tab}`).classList.add("active");
    });
});

/* ------------- toggle raw global ------------- */
const toggleRaw = el("toggleRaw");

/* =========================================================
   ========================== EVENTO ========================
   ========================================================= */

const evEls = {
    alert: el("ev_alert"),
    raw: el("ev_raw"),
    tbody: el("ev_tbody"),
    idBuscar: el("ev_idBuscar"),
    crear_id: el("ev_crear_id"),
    crear_edicion: el("ev_crear_edicion"),
    crear_fecha: el("ev_crear_fecha"),
    upd_id: el("ev_upd_id"),
    upd_edicion: el("ev_upd_edicion"),
    upd_fecha: el("ev_upd_fecha"),
    del_id: el("ev_del_id"),
    btnListar: el("ev_btnListar"),
    btnBuscar: el("ev_btnBuscar"),
    btnCrear: el("ev_btnCrear"),
    btnActualizar: el("ev_btnActualizar"),
    btnEliminar: el("ev_btnEliminar")
};

function evRenderTable(data){
    const arr = toArray(data);
    evEls.tbody.innerHTML = "";
    if(arr.length === 0){
        evEls.tbody.innerHTML = `<tr><td colspan="3" class="muted">Sin resultados</td></tr>`;
        return;
    }
    evEls.tbody.innerHTML = arr.map(ev => `
    <tr>
      <td>${ev.id_Evento ?? ""}</td>
      <td>${ev.no_edicion ?? ""}</td>
      <td>${ev.fecha ?? ""}</td>
    </tr>`).join("");
}

/* --- API Evento --- */
async function evListarTodos(){
    try{
        const res = await fetch(`${BASE}/getAllEvento`, {cache:"no-store"});
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        evRenderTable(data); showRaw(evEls.raw, toggleRaw, data);
        showAlert(evEls.alert, "Listado de eventos actualizado ✅", "ok");
    }catch(err){ showAlert(evEls.alert, `Error al listar: ${err.message}`, "err"); }
}
async function evBuscarById(){
    const id = Number(evEls.idBuscar.value);
    if(!Number.isInteger(id) || id<=0) return showAlert(evEls.alert, "Ingresa un ID válido (>0).", "err");
    try{
        const res = await fetch(`${BASE}/evento/getEventoPor${id}`, {cache:"no-store"});
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        evRenderTable(data); showRaw(evEls.raw, toggleRaw, data);
        showAlert(evEls.alert, `Búsqueda de evento id=${id} lista ✅`, "ok");
    }catch(err){ showAlert(evEls.alert, `Error al buscar: ${err.message}`, "err"); }
}
async function evCrear(){
    const id = Number(evEls.crear_id.value);
    const ed = Number(evEls.crear_edicion.value);
    const fe = evEls.crear_fecha.value;
    if(!id || !ed || !fe) return showAlert(evEls.alert, "Completa id_Evento, no_edicion y fecha.", "err");
    if(fe > todayStr()) return showAlert(evEls.alert, "La fecha no puede ser futura.", "err");
    try{
        const res = await fetch(`${BASE}/createEvento`, {
            method:"POST", headers:{"Content-Type":"application/json"},
            body: JSON.stringify({id_Evento:id, no_edicion:ed, fecha:fe})
        });
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        showAlert(evEls.alert, "Evento creado ✅", "ok"); await evListarTodos();
    }catch(err){ showAlert(evEls.alert, `Error al crear: ${err.message}`, "err"); }
}
async function evActualizar(){
    const id = Number(evEls.upd_id.value);
    const ed = Number(evEls.upd_edicion.value);
    const fe = evEls.upd_fecha.value;
    if(!id || !ed || !fe) return showAlert(evEls.alert, "Completa id, no_edicion y fecha.", "err");
    if(fe > todayStr()) return showAlert(evEls.alert, "La fecha no puede ser futura.", "err");
    try{
        const res = await fetch(`${BASE}/evento/${id}`, {
            method:"PUT", headers:{"Content-Type":"application/json"},
            body: JSON.stringify({no_edicion: ed, fecha: fe})
        });
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        showAlert(evEls.alert, `Evento ${id} actualizado ✅`,"ok"); await evListarTodos();
    }catch(err){ showAlert(evEls.alert, `Error al actualizar: ${err.message}`, "err"); }
}
async function evEliminar(){
    const id = Number(evEls.del_id.value);
    if(!Number.isInteger(id) || id<=0) return showAlert(evEls.alert, "Ingresa un ID válido (>0).", "err");
    if(!confirm(`¿Eliminar evento ${id}?`)) return;
    try{
        const res = await fetch(`${BASE}/evento/${id}`, {method:"DELETE", cache:"no-store"});
        if(res.status === 404) return showAlert(evEls.alert, `No existe evento con id=${id}.`, "warn");
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        showAlert(evEls.alert, `Evento ${id} eliminado ✅`, "ok"); await evListarTodos();
    }catch(err){ showAlert(evEls.alert, `Error al eliminar: ${err.message}`, "err"); }
}

/* wiring evento */
evEls.btnListar.addEventListener("click", evListarTodos);
evEls.btnBuscar.addEventListener("click", evBuscarById);
evEls.btnCrear.addEventListener("click", evCrear);
evEls.btnActualizar.addEventListener("click", evActualizar);
evEls.btnEliminar.addEventListener("click", evEliminar);

/* limpiadores evento */
document.querySelectorAll('[data-reset="evento-create"]').forEach(btn=>{
    btn.addEventListener("click", ()=>{
        evEls.crear_id.value = evEls.crear_edicion.value = evEls.crear_fecha.value = "";
    });
});
document.querySelectorAll('[data-reset="evento-update"]').forEach(btn=>{
    btn.addEventListener("click", ()=>{
        evEls.upd_id.value = evEls.upd_edicion.value = evEls.upd_fecha.value = "";
    });
});


/* =========================================================
   ======================== CUIDADOR =======================
   ========================================================= */

const cuEls = {
    alert: el("cu_alert"),
    raw: el("cu_raw"),
    tbody: el("cu_tbody"),

    idBuscar: el("cu_idBuscar"),
    btnListar: el("cu_btnListar"),
    btnBuscar: el("cu_btnBuscar"),
    btnCrear: el("cu_btnCrear"),
    btnActualizar: el("cu_btnActualizar"),
    btnEliminar: el("cu_btnEliminar"),
    del_id: el("cu_del_id"),

    // crear
    c_id: el("cu_crear_id"),
    c_nombre: el("cu_crear_nombre"),
    c_apPat: el("cu_crear_apPat"),
    c_apMat: el("cu_crear_apMat"),
    c_fnac: el("cu_crear_fnac"),
    c_sexo: el("cu_crear_sexo"),
    c_ciudad: el("cu_crear_ciudad"),
    c_calle: el("cu_crear_calle"),
    c_colonia: el("cu_crear_colonia"),
    c_cp: el("cu_crear_cp"),
    c_noInt: el("cu_crear_noInt"),
    c_noExt: el("cu_crear_noExt"),
    c_horario: el("cu_crear_horario"),
    c_loc: el("cu_crear_locacion"),
    c_sal: el("cu_crear_salario"),

    // update
    u_id: el("cu_upd_id"),
    u_nombre: el("cu_upd_nombre"),
    u_apPat: el("cu_upd_apPat"),
    u_apMat: el("cu_upd_apMat"),
    u_fnac: el("cu_upd_fnac"),
    u_sexo: el("cu_upd_sexo"),
    u_ciudad: el("cu_upd_ciudad"),
    u_calle: el("cu_upd_calle"),
    u_colonia: el("cu_upd_colonia"),
    u_cp: el("cu_upd_cp"),
    u_noInt: el("cu_upd_noInt"),
    u_noExt: el("cu_upd_noExt"),
    u_horario: el("cu_upd_horario"),
    u_loc: el("cu_upd_locacion"),
    u_sal: el("cu_upd_salario"),
};

function cuRenderTable(data){
    const arr = toArray(data);
    cuEls.tbody.innerHTML = "";
    if(arr.length === 0){
        cuEls.tbody.innerHTML = `<tr><td colspan="15" class="muted">Sin resultados</td></tr>`;
        return;
    }
    cuEls.tbody.innerHTML = arr.map(c => `
    <tr>
      <td>${c.id_Individuo ?? ""}</td>
      <td>${c.nombre ?? ""}</td>
      <td>${c.apellido_Paterno ?? ""}</td>
      <td>${c.apellido_Materno ?? ""}</td>
      <td>${c.fecha_Nacimiento ?? ""}</td>
      <td>${c.sexo ?? ""}</td>
      <td>${c.ciudad ?? ""}</td>
      <td>${c.calle ?? ""}</td>
      <td>${c.colonia ?? ""}</td>
      <td>${c.codigo_Postal ?? ""}</td>
      <td>${c.no_Interior ?? ""}</td>
      <td>${c.no_Exterior ?? ""}</td>
      <td>${c.horario ?? ""}</td>
      <td>${c.locacion ?? ""}</td>
      <td>${(c.salario ?? "")}</td>
    </tr>
  `).join("");
}

/* --- Validaciones Cuidador --- */
const HORARIOS = ["9:00-15:00","15:00-21:00"];
const LOCACIONES = ["Entrada CU","Rectoría","Universum"];

function cuValidateCommon(obj, isCreate){
    const today = todayStr();

    // Requeridos por DDL:
    const required = [
        ["nombre", "Nombre"],
        ["apellido_Paterno", "Apellido_Paterno"],
        ["apellido_Materno", "Apellido_Materno"],
        ["fecha_Nacimiento", "Fecha_Nacimiento"],
        ["sexo", "Sexo"],
        ["ciudad", "Ciudad"],
        ["calle", "Calle"],
        ["colonia", "Colonia"],
        ["codigo_Postal", "Codigo_Postal"],
        ["no_Interior", "No_Interior"],
        ["locacion", "Locacion"],
        ["salario", "Salario"]
    ];
    if(isCreate){
        required.unshift(["id_Individuo", "id_Individuo"]);
    }
    for(const [k,label] of required){
        if(!notEmpty(obj[k]) && obj[k] !== 0){
            return `${label} es obligatorio.`;
        }
    }
    // Reglas
    if(obj.fecha_Nacimiento > today) return "Fecha_Nacimiento no puede ser futura.";
    if(!/^[FMX]$/.test(obj.sexo)) return "Sexo debe ser F, M o X.";
    if(!/^\d{5}$/.test(obj.codigo_Postal)) return "Codigo_Postal debe tener 5 dígitos.";
    if(Number(obj.salario) < 0) return "Salario debe ser ≥ 0.";
    if(!LOCACIONES.includes(obj.locacion)) return "Locacion inválida (Entrada CU, Rectoría o Universum).";
    // Horario es opcional, pero si viene, valida
    if(notEmpty(obj.horario) && !HORARIOS.includes(obj.horario)) return "Horario inválido (9:00-15:00 o 15:00-21:00).";
    return null;
}

/* --- API Cuidador --- */
async function cuListarTodos(){
    try{
        const res = await fetch(`${BASE}/cuidador`, {cache:"no-store"});
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        cuRenderTable(data); showRaw(cuEls.raw, toggleRaw, data);
        showAlert(cuEls.alert, "Listado de cuidadores actualizado ✅","ok");
    }catch(err){ showAlert(cuEls.alert, `Error al listar: ${err.message}`, "err"); }
}
async function cuBuscarById(){
    const id = Number(cuEls.idBuscar.value);
    if(!Number.isInteger(id) || id<=0) return showAlert(cuEls.alert, "Ingresa un ID válido (>0).","err");
    try{
        const res = await fetch(`${BASE}/cuidador/${id}`, {cache:"no-store"});
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        const data = await res.json();
        cuRenderTable(data); showRaw(cuEls.raw, toggleRaw, data);
        showAlert(cuEls.alert, `Búsqueda cuidador id=${id} lista ✅`,"ok");
    }catch(err){ showAlert(cuEls.alert, `Error al buscar: ${err.message}`, "err"); }
}
async function cuCrear(){
    // JSON acorde a tu modelo (nombres exactos)
    const body = {
        id_Individuo: Number(cuEls.c_id.value),
        nombre: cuEls.c_nombre.value,
        apellido_Paterno: cuEls.c_apPat.value,
        apellido_Materno: cuEls.c_apMat.value,
        fecha_Nacimiento: cuEls.c_fnac.value,
        sexo: (cuEls.c_sexo.value || "").toUpperCase(),
        ciudad: cuEls.c_ciudad.value,
        calle: cuEls.c_calle.value,
        colonia: cuEls.c_colonia.value,
        codigo_Postal: cuEls.c_cp.value,
        no_Interior: cuEls.c_noInt.value,
        no_Exterior: toNullIfBlank(cuEls.c_noExt.value),
        horario: toNullIfBlank(cuEls.c_horario.value),
        locacion: cuEls.c_loc.value,
        salario: Number(cuEls.c_sal.value)
    };
    const err = cuValidateCommon(body, true);
    if(err) return showAlert(cuEls.alert, err, "err");

    try{
        const res = await fetch(`${BASE}/cuidador`, {
            method:"POST", headers:{"Content-Type":"application/json"},
            body: JSON.stringify(body)
        });
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        showAlert(cuEls.alert, "Cuidador creado ✅", "ok"); await cuListarTodos();
    }catch(e){ showAlert(cuEls.alert, `Error al crear: ${e.message}`, "err"); }
}
async function cuActualizar(){
    const id = Number(cuEls.u_id.value);
    if(!Number.isInteger(id) || id<=0) return showAlert(cuEls.alert, "Ingresa un ID válido (>0).","err");

    const body = {
        nombre: cuEls.u_nombre.value,
        apellido_Paterno: cuEls.u_apPat.value,
        apellido_Materno: cuEls.u_apMat.value,
        fecha_Nacimiento: cuEls.u_fnac.value,
        sexo: (cuEls.u_sexo.value || "").toUpperCase(),
        ciudad: cuEls.u_ciudad.value,
        calle: cuEls.u_calle.value,
        colonia: cuEls.u_colonia.value,
        codigo_Postal: cuEls.u_cp.value,
        no_Interior: cuEls.u_noInt.value,
        no_Exterior: toNullIfBlank(cuEls.u_noExt.value),
        horario: toNullIfBlank(cuEls.u_horario.value),
        locacion: cuEls.u_loc.value,
        salario: Number(cuEls.u_sal.value)
    };
    const err = cuValidateCommon(body, false);
    if(err) return showAlert(cuEls.alert, err, "err");

    try{
        const res = await fetch(`${BASE}/cuidador/${id}`, {
            method:"PUT", headers:{"Content-Type":"application/json"},
            body: JSON.stringify(body)
        });
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        showAlert(cuEls.alert, `Cuidador ${id} actualizado ✅`, "ok"); await cuListarTodos();
    }catch(e){ showAlert(cuEls.alert, `Error al actualizar: ${e.message}`, "err"); }
}
async function cuEliminar(){
    const id = Number(cuEls.del_id.value);
    if(!Number.isInteger(id) || id<=0) return showAlert(cuEls.alert, "Ingresa un ID válido (>0).", "err");
    if(!confirm(`¿Eliminar cuidador ${id}?`)) return;
    try{
        const res = await fetch(`${BASE}/cuidador/${id}`, {method:"DELETE", cache:"no-store"});
        if(res.status === 404) return showAlert(cuEls.alert, `No existe cuidador con id=${id}.`, "warn");
        if(!res.ok) throw new Error(`HTTP ${res.status}`);
        showAlert(cuEls.alert, `Cuidador ${id} eliminado ✅`, "ok"); await cuListarTodos();
    }catch(e){ showAlert(cuEls.alert, `Error al eliminar: ${e.message}`, "err"); }
}

/* wiring cuidador */
cuEls.btnListar.addEventListener("click", cuListarTodos);
cuEls.btnBuscar.addEventListener("click", cuBuscarById);
cuEls.btnCrear.addEventListener("click", cuCrear);
cuEls.btnActualizar.addEventListener("click", cuActualizar);
cuEls.btnEliminar.addEventListener("click", cuEliminar);

/* limpiadores cuidador */
document.querySelectorAll('[data-reset="cuidador-create"]').forEach(btn=>{
    btn.addEventListener("click", ()=>{
        [
            "c_id","c_nombre","c_apPat","c_apMat","c_fnac","c_sexo","c_ciudad","c_calle","c_colonia",
            "c_cp","c_noInt","c_noExt","c_horario","c_loc","c_sal"
        ].forEach(k => cuEls[k].value = "");
    });
});
document.querySelectorAll('[data-reset="cuidador-update"]').forEach(btn=>{
    btn.addEventListener("click", ()=>{
        [
            "u_id","u_nombre","u_apPat","u_apMat","u_fnac","u_sexo","u_ciudad","u_calle","u_colonia",
            "u_cp","u_noInt","u_noExt","u_horario","u_loc","u_sal"
        ].forEach(k => cuEls[k].value = "");
    });
});

/* ==== carga inicial: listar eventos por default ==== */
evListarTodos();
