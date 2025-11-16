#!/usr/bin/env python3
import os
import subprocess
import signal
import glob
import time

ports_to_kill = [
    8080,
    8081,
    8082,
    3000 
]

def find_pid_on_port(port):
    """
    Trouve le PID d'un processus écoutant sur un port donné.
    Utilise 'lsof' (pour macOS/Linux).
    """
    try:    
        command = ['lsof', '-i', f'tcp:{port}', '-t']
        result = subprocess.run(command, capture_output=True, text=True, check=False)
        
        output = result.stdout.strip()
        if output:        
            pid = int(output.split('\n')[0])
            return pid
    except Exception as e:
        print(f"  Erreur en cherchant le port {port}: {e}")
    return None

def kill_process(pid):
    """Tente de tuer un processus par son PID."""
    try:
        os.kill(pid, signal.SIGTERM)
        print(f"  Signal SIGTERM envoyé au PID {pid}.")
    except ProcessLookupError:
        print(f"  Processus {pid} non trouvé (déjà arrêté ?).")
    except Exception as e:
        print(f"  Erreur lors de l'arrêt du PID {pid}: {e}")

print("Nettoyage des services par port...")

for port in ports_to_kill:
    print(f"Recherche du processus sur le port {port}...")
    pid = find_pid_on_port(port)
    
    if pid:
        print(f"  Processus trouvé ! (PID: {pid})")
        kill_process(pid)
    else:
        print(f"  Aucun processus trouvé sur le port {port}.")

time.sleep(1)

print("\nNettoyage des fichiers de log et de PID...")

pid_file = 'project.pids'
if os.path.exists(pid_file):
    try:
        os.remove(pid_file)
        print(f" - {pid_file} supprimé.")
    except Exception as e:
        print(f" - Erreur en supprimant {pid_file}: {e}")

log_files = glob.glob('*.log')
if not log_files:
    print("Aucun fichier .log trouvé à la racine.")
else:
    for log_file in log_files:
        try:
            os.remove(log_file)
            print(f" - {log_file} supprimé.")
        except Exception as e:
            print(f" - Erreur en supprimant {log_file}: {e}")

print("\n✅ Nettoyage terminé.")